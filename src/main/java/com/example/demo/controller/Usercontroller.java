package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.Userservice;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class Usercontroller {

	private Userservice userservice;

	public Usercontroller(Userservice userservice) {
		this.userservice = userservice;
	}

	@GetMapping("/user/{id}")
	public Mono<User> procesUser(@PathVariable Long id) {
			return userservice.getByUser(id);
	}

}
