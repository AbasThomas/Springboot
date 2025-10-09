package com.example.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Car {
    private final Engine engine;

    @Autowired
    public Car(Engine engine){
        this.engine = engine;
    }

    public void StartCar(){
        engine.start();
        System.out.println("Car is running");
    }

}
