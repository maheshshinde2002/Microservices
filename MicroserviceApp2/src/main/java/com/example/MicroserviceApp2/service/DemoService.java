package com.example.MicroserviceApp2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    @Autowired
    private DemoFeignClient feignClient;


    public  String getCourseInfo()
    {

//        RestTemplate restTemplate=new RestTemplate();
//        ResponseEntity<String> response= restTemplate.
//                getForEntity("http://localhost:8481/course-info",String.class);
//
//        return  response.getBody() +"Coming from another RestAPI ! ";
        ResponseEntity<String>response=feignClient.getCourseInfo();

        return response.getBody()+" Coming from another RESTAPI : ";
    }
}
