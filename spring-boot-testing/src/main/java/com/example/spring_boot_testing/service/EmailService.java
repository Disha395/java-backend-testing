package com.example.spring_boot_testing.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public String sendWelcomeEmail(String email) {
        return "Email sent to " + email;
    }
}