package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Order;
import com.example.demo.entity.Profileentity;
import com.example.demo.entity.User;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import reactor.core.publisher.Mono;

//@JsonInclude(value = Include.NON_NULL)
@JsonPropertyOrder({ "user", "profile", "orders", "status" })
public class Apiresponse {

	private User user;

	private Profileentity profile;

	private List<Order> orders;

	private String status;
	
	private String message;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Profileentity getProfile() {
		return profile;
	}

	public void setProfile(Profileentity profile) {
		this.profile = profile;
	}

	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

	public String getStatus() {
		return status;
	}
	

	public void setStatus(String status) {
		this.status = status;
	}
	
	

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
	


	public Apiresponse(User user, Profileentity profile, List<Order> orders, String status, String message) {
		super();
		this.user = user;
		this.profile = profile;
		this.orders = orders;
		this.status = status;
		this.message = message;
	}

	public Apiresponse() {
		super();
	}

}
