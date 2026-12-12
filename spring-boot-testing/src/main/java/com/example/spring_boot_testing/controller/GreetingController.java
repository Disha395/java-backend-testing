package com.example.spring_boot_testing.controller;

import com.example.spring_boot_testing.dto.UserRequest;

import com.example.spring_boot_testing.dto.UserResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;

@RestController
public class GreetingController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Alex!";
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "Welcome, " + name + "!";
    }

    @PostMapping("/users")
    public UserResponse createUser(@Valid @RequestBody UserRequest userRequest) {

        return new UserResponse(
                1L,
                userRequest.getName(),
                userRequest.getEmail()
        );
    }

}