package com.example.SubscriberApp.service;

import com.example.SubscriberApp.model.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaSubscriberService {

    @KafkaListener(topics = "telusko-topic", groupId = "group1")
    public void consume(Customer cx) {

        System.out.println(" Message received in Subscriber App:");
        System.out.println(cx);
    }
}
