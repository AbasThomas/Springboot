package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Engine {
    //constructor injection
    public void start(){
        System.out.println("Engine Started");
    }

}
