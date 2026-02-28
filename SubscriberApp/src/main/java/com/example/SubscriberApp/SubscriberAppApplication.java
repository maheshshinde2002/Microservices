package com.example.SubscriberApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class SubscriberAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SubscriberAppApplication.class, args);
	}
}
