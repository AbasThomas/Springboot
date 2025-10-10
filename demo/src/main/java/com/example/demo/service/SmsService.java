package com.example.demo.service;

import com.example.demo.model.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class SmsService implements NotificationService {
    @Override
    public void sendMessage(String message){
        System.out.println("Sending sms " + message);
    }
}
