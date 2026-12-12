package com.example.spring_boot_testing.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {

    private final GreetingService greetingService;

    public WelcomeService(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String welcome(String name) {
        return greetingService.greet(name) + ". Welcome aboard!";
    }
}