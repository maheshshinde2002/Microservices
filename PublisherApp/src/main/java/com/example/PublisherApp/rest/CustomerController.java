package com.example.PublisherApp.rest;

import com.example.PublisherApp.model.Customer;
import com.example.PublisherApp.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    @Autowired
    private KafkaService service;

    @PostMapping("/addcx")
    public String  addCx(@RequestBody Customer cx){
        return service.addCxMessage(cx);
    }
}
