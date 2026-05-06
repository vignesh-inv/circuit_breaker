package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Apiresponse;
import com.example.demo.service.Mainservice;
import com.fasterxml.jackson.core.JsonProcessingException;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class Maincontroller {

	private Mainservice mainservice;

	public Maincontroller(Mainservice mainservice) {
		this.mainservice = mainservice;
	}
	
	@GetMapping("/user-full/{id}")
	public Mono<ResponseEntity<Apiresponse>> callOtherApis (@PathVariable Long id) throws JsonProcessingException{
		return mainservice.callApi(id).map(ResponseEntity::ok)
				.defaultIfEmpty(ResponseEntity.notFound().build());
	}

}
