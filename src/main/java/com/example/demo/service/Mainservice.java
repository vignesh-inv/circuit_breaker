package com.example.demo.service;

import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.Apiresponse;
import com.example.demo.dto.UserandProfile;
import com.example.demo.entity.Order;
import com.example.demo.entity.Profileentity;
import com.example.demo.entity.User;

import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;
import tools.jackson.databind.ObjectMapper;

@Service
public class Mainservice {
	
	private final Logger log = LoggerFactory.getLogger(Mainservice.class);

	private final WebClient client;
	
	private final ObjectMapper mapper;

	public Mainservice(WebClient client,ObjectMapper mapper) {
		this.client = client;
		this.mapper=mapper;
	}

	public Mono<Apiresponse> callApi(Long id) {

		Mono<UserandProfile> userAndProfile = client.get().uri("http://localhost:8090/api/user/{id}", id)
				.retrieve().onStatus(status-> status.isError(), res->res.bodyToMono(String.class)
						.flatMap(error-> Mono.error(new RuntimeException("User api faild: "))))
				.bodyToMono(User.class)
				.flatMap(user -> client.get().uri("http://localhost:8090/api/profile/{id}", user.getId())
						.retrieve()
						.onStatus(status->status.isError(),res->res.bodyToMono(String.class)
						.flatMap(error-> Mono.error(new RuntimeException("Profile api faild"))))
						.bodyToMono(Profileentity.class)
				.map(profile->new UserandProfile(user, profile)));
		
		Mono<List<Order>> order = client.get().uri("http://localhost:8090/api/order/{id}",id)
				.retrieve().bodyToFlux(Order.class).collectList()
				.doOnNext(l->log.info("Order api is called: {}",mapper.writeValueAsString(l)))
				.timeout(Duration.ofSeconds(3)).retryWhen(Retry.max(2)
				.doBeforeRetry(s->log.warn("Retry {} due to:{} ",	s.totalRetries()+1,s.failure().getMessage())))
					.onErrorResume(e->{
						log.warn("Order api faild: {}",e.getMessage());
						return Mono.just(List.of());
					});

		return Mono.zip(userAndProfile, order).map(res->{
			
			UserandProfile up = res.getT1();
			
			List<Order> orders = res.getT2();
			
			String status = orders.isEmpty() ? "PARTIAL_SUCCESS" : "SUCCESS";
			
			return new Apiresponse(up.user(),up.profileentity(),orders,status);
		
		})
			.doOnSuccess(e->log.info("The api has been passed"))
				.onErrorResume(e->  {
					log.error("The sequaial api is faild: {}", e.getMessage());
					
					return Mono.just(new Apiresponse(null, null, List.of(), "FAILED"));
			
				});
	}

}
