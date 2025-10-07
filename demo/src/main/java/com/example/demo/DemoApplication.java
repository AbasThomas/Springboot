package com.example.demo;

import com.example.demo.model.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication  {
	private final Car car;

	@Autowired
	public DemoApplication(Car car){
		this.car = car;

	}
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	public void run(String...args){
		car.StartCar();
	}
}
