package com.example.MicroserviceApp2.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "MICROSERVICEAPP1")
public interface DemoFeignClient {

    @GetMapping("/course-info")
    public ResponseEntity<String>getCourseInfo();
}
