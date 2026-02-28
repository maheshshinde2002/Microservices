package com.example.PublisherApp.service;

import com.example.PublisherApp.model.Customer;
import com.example.PublisherApp.util.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {


    @Autowired
    private KafkaTemplate<String, Customer>kafkaTemplate;

    public String addCxMessage(Customer cx){
        kafkaTemplate.send(AppConstants.TOPIC_NAME,cx);
        return "Customer Data Added Into Kafka server ";

    }
}
