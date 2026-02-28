package com.example.RedisSpringBootApp.rest;


import com.example.RedisSpringBootApp.model.Country;
import com.example.RedisSpringBootApp.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class CountryController {


    @Autowired
    private CountryService service;

    @PostMapping("/add-country")
    public  String addCOUNTRY(@RequestBody Country country){

        return  service.addCountry(country);

    }

    @GetMapping("/get-country")
    public Collection<Object> getCountry(){
        return  service.getAllCountries();
    }
}
