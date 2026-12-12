package com.example.spring_boot_testing.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeNotificationService {

    private final EmailService emailService;

    public WelcomeNotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    public String notifyUser(String email) {
        return emailService.sendWelcomeEmail(email);
    }
}