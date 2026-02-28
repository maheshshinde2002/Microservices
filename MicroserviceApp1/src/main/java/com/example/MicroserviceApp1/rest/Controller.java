package com.example.MicroserviceApp1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
     private Environment env;

    @GetMapping("/course-info")
    public ResponseEntity<String>getCourseInfo()
    {
        String portNo=env.getProperty("server.port");
        String info="New Data Engineer Course Is Coming !"+ portNo;
        return  new ResponseEntity<String>(info, HttpStatus.OK);
    }
}
