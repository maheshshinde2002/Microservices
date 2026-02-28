package com.example.MicroserviceApp2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
class MicroserviceApp2Application {

    public static void main(String[] args) {
        SpringApplication.run(MicroserviceApp2Application.class, args);
    }

}

/*
Postman
   ↓
App2 Controller
   ↓
App2 Service
   ↓
Feign Client
   ↓
Eureka Server
   ↓
App1 Instance (8081/8082/8083)
   ↓
Response back*/

