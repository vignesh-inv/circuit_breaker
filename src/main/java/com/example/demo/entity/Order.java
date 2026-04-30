package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("orderitem")
public class Order {

	@Id
	private Long orderid;

	private String productname;

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public Long getOrderid() {
		return orderid;
	}

	public void setOrderid(Long orderid) {
		this.orderid = orderid;
	}

	public Order(Long orderid, String productname) {
		super();
		this.orderid = orderid;
		this.productname = productname;
	}

	public Order() {
		super();
	}

}
