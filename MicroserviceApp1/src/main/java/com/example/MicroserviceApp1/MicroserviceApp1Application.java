package com.example.MicroserviceApp1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient

public class MicroserviceApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceApp1Application.class, args);
	}

}
