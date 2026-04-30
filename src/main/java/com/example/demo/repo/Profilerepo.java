package com.example.demo.repo;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Profileentity;

@Repository
public interface Profilerepo extends ReactiveCrudRepository<Profileentity, Long> {

}
