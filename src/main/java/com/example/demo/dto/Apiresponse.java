package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Order;
import com.example.demo.entity.Profileentity;
import com.example.demo.entity.User;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(value = Include.NON_NULL)
@JsonPropertyOrder({ "user", "profile", "orders", "status" })
public class Apiresponse {

	private User user;

	private Profileentity profile;

	private List<Order> orders;

	private String status;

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

	public Apiresponse(User user, Profileentity profile, List<Order> orders, String status) {
		super();
		this.user = user;
		this.profile = profile;
		this.orders = orders;
		this.status = status;
	}
	


	public Apiresponse() {
		super();
	}

}
