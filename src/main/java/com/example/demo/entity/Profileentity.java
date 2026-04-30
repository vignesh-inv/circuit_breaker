package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("profile")
public class Profileentity {

	@Id
	private Long userid;
	
	private String name;
	
	private int age;

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Profileentity(Long userid, String name, int age) {
		super();
		this.userid = userid;
		this.name = name;
		this.age = age;
	}

	public Profileentity() {
		super();
	}
	
	
}
