package com.example.spring_boot_testing.service;

import org.springframework.stereotype.Service;

@Service //This tells Spring that GreetingService is a Spring-managed bean.
public class GreetingService {
    public String greet(String name){
        return  "Hello, " + name;
    }

}
