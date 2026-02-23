package com.example.demo;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);
		 MakeMyTripService bean = run.getBean(MakeMyTripService.class);
		 List<Ticket> list = bean.getTickets();
		System.out.println(list);
	}

}
