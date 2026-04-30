package com.example.demo.repo;

import java.util.List;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Order;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface Orderrepo extends ReactiveCrudRepository<Order, Long> {

	@Query("select * from orderitem where orderid in (:ids)")
	Flux<Order> listoforder(List<Long> listofid);
	
}
