package com.example.MicroserviceApp2.rest;

import com.example.MicroserviceApp2.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
     private DemoService demoService;
    @GetMapping("/course-details")
    public ResponseEntity<String>getCourseInfo()
    {

        String info= demoService.getCourseInfo();
        return  new ResponseEntity<String>(info, HttpStatus.OK);
    }
}
