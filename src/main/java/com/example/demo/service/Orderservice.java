package com.example.demo.service;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repo.Orderrepo;

import reactor.core.publisher.Mono;

@Service
public class Orderservice {
	
	private final Logger log = LoggerFactory.getLogger(Orderservice.class);

	private Orderrepo orderrepo;

	public Orderservice(Orderrepo orderrepo) {
		this.orderrepo = orderrepo;
	}


	public Mono<List<Order>> Processorder(List<Long> id) {
		
		return orderrepo.listoforder(id).collectList()
				.onErrorResume(e->{ log.error("The order api failed : {}",e.getMessage());
			return Mono.just(List.of());
			
		});
	}

}
