package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Profileentity;
import com.example.demo.repo.Profilerepo;

import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

@Service
public class profileservice {

	private final Logger log = LoggerFactory.getLogger(profileservice.class);

	private Profilerepo profilerepo;

	private ObjectMapper mapper;

	public profileservice(Profilerepo profilerepo, ObjectMapper mapper) {
		this.profilerepo = profilerepo;
		this.mapper = mapper;
	}

	public Mono<Profileentity> findUser(Long id) {

		Mono<Profileentity> profile = profilerepo.findById(id)
				.switchIfEmpty((Mono.error(new RuntimeException("User not found"))))
				.doOnNext(l -> log.info("The Profile api called :{} ", mapper.writeValueAsString(l)))
				.doOnError(l -> log.error("The Profile api fail due to :{} ", l.getMessage()));

		return profile;
	}

}
