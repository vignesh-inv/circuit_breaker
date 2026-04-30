package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repo.Userrepo;

import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

@Service
public class Userservice {

	private Userrepo userrepo;

	private ObjectMapper mapper;

	public Userservice(Userrepo userrepo, ObjectMapper mapper) {
		this.userrepo = userrepo;
		this.mapper = mapper;
	}

	private final Logger log = LoggerFactory.getLogger(Userservice.class);

	public Mono<User> getByUser(Long id) {

		Mono<User> user = userrepo.findById(id)
				.doOnNext(l -> log.info("the user api called: {}", mapper.writeValueAsString(l)))
				.switchIfEmpty(Mono.error(new RuntimeException("User not found")))
				.doOnError(l -> {
					log.error("The api called faild: {}", mapper.writeValueAsString(l.getMessage()));
				});
		return user;
	}

}
