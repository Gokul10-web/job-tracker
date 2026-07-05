package com.gokul.jobtracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gokul.jobtracker.entity.User;
import com.gokul.jobtracker.service.UserService;

import com.gokul.jobtracker.dto.LoginRequest;
import com.gokul.jobtracker.dto.LoginResponse;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
public LoginResponse login(@RequestBody LoginRequest request) {

    return userService.loginUser(
            request.getUsername(),
            request.getPassword());

}

}