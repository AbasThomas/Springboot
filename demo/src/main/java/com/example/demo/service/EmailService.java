package com.example.demo.service;

import com.example.demo.model.NotificationService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailService implements NotificationService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email " + message);
    }
}
