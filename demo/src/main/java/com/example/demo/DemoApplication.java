package com.example.demo;

import com.example.demo.model.Car;
import com.example.demo.model.NotificationService;
import com.example.demo.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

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

//	public v/
//	@Bean
//	public CommandLineRunner run(ApplicationContext context){
//		return args -> {
//			Car car = context.getBean(Car.class);
//					car.StartCar();
//		};
//	}
	@Bean
	public CommandLineRunner run(ApplicationContext context){
		return args ->{
//			NotificationService notificationService = context.getBean(NotificationService.class);
//			notificationService.sendMessage("Hello from spring");
            PaymentService paymentService = context.getBean(PaymentService.class);
            paymentService.processPayment();
		};

	}
}
