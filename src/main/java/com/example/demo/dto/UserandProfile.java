package com.example.demo.dto;

import com.example.demo.entity.Profileentity;
import com.example.demo.entity.User;

public record UserandProfile(User user, Profileentity profileentity,String error) {

}
