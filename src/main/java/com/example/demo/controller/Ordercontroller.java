package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Order;
import com.example.demo.service.Orderservice;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class Ordercontroller {
	
	private Orderservice orderservice;
	
	public Ordercontroller(Orderservice orderservice) {
		this.orderservice=orderservice;
	}
	
	@GetMapping("/order/{id}")
	public Mono<List<Order>> getALLorder(@PathVariable List<Long> id){
		return orderservice.Processorder(id);
	}

}
