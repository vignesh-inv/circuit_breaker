package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Profileentity;
import com.example.demo.service.profileservice;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class Profilecontroller {
	
	private profileservice profileservice;
	
	
	public Profilecontroller(profileservice profileservice) {
		
		this.profileservice=profileservice;
	}
	
	
	@GetMapping("/profile/{id}")
	public Mono<Profileentity> findProfile(@PathVariable Long id){
		
		return profileservice.findUser(id);
		
	}

}
