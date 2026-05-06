package com.example.demo.service;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.Apiresponse;
import com.example.demo.dto.UserandProfile;
import com.example.demo.entity.Order;
import com.example.demo.entity.Profileentity;
import com.example.demo.entity.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

@Service
public class Mainservice {

	private final Logger log = LoggerFactory.getLogger(Mainservice.class);

	private final WebClient client;

	private final ObjectMapper mapper;
	
	private final CircuitBreaker circuitBreaker;

	public Mainservice(WebClient client, ObjectMapper mapper,CircuitBreakerRegistry registry) {
		this.client = client;
		this.mapper = mapper;
		this.circuitBreaker = registry.circuitBreaker("orderservice");
	}

	public Mono<Apiresponse> callApi(Long id) throws JsonProcessingException {

		Mono<UserandProfile> userProfile = userAndProfile(id);

		Mono<List<Order>> order = orderapi(id);

		return Mono.zip(userProfile, order).map(res -> {

			UserandProfile up = res.getT1();

			List<Order> orders = res.getT2();

			String status = orders.isEmpty() || up.user()==null||up.profileentity()==null ? "PARTIAL_SUCCESS" : "SUCCESS";

			return new Apiresponse(up.user(), up.profileentity(), orders, status,up.error());

		}).doOnSuccess(e -> log.info("The api has been passed {} " ));
	}

   
    


    public Mono<List<Order>> orderapi(Long id) {
        return Mono.defer(() ->
            client.get()
                    .uri("http://localhost:8070/api/order/{id}", id)
                    .retrieve()
                    .bodyToFlux(Order.class)
                    .collectList()
                    .timeout(Duration.ofSeconds(3))
                    .retryWhen(
                        Retry.max(2).doBeforeRetry(
                            s -> log.warn("Retry {} due to: {}", 
                                s.totalRetries() + 1, 
                                s.failure().getMessage())
                        )
                    )
        )
        .onErrorResume(ex -> {
            log.warn("FALLBACK TRIGGERED: {}", ex.getMessage());
            circuitBreaker.onError(0, TimeUnit.MILLISECONDS, ex);
            return Mono.just(List.of());
        })
        .doOnSuccess(result -> 
            circuitBreaker.onSuccess(0, TimeUnit.MILLISECONDS)
        );
    }

	public Mono<UserandProfile> userAndProfile(Long id) {
		return client.get().uri("http://localhost:8090/api/user/{id}", id).retrieve()
				.onStatus(status -> status.isError(),
						res -> res.bodyToMono(String.class)
								.flatMap(error -> Mono.error(new RuntimeException("User api faild "))))
				.bodyToMono(User.class)
				.flatMap(user -> client.get().uri("http://localhost:8070/api/profile/{id}", user.getId()).retrieve()
						.onStatus(status -> status.isError(),
								res -> res.bodyToMono(String.class)
										.flatMap(error -> Mono.error(new RuntimeException("Profile api faild"))))
						.bodyToMono(Profileentity.class).map(profile -> new UserandProfile(user, profile,null)))
				.onErrorResume(e -> {
					log.error("The user and profile apis faild: {}", e.getMessage());
					return Mono.just(new UserandProfile(null, null,e.getMessage()));
				});

	}


}
