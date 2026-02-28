package com.example.GradleDemoPro.rest;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerDemo {

    @GetMapping("/info")
    public String GetInfo()
    {
        return "Hi From Gradle ! ";
    }
}
