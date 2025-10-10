package com.example.demo.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class PaymentService {
    public void processPayment() {
        System.out.println("Processing payment...");
    }

}
