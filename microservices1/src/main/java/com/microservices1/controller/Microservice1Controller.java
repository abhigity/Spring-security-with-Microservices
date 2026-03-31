package com.microservices1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ms1")
public class Microservice1Controller {


    // provide token of user with role "ADMIN" to access this endpoint
    // localhost:5555/micro1/api/v1/ms1/message
    @GetMapping("/message")
    public String getData(){
        return "From Microservices-1";
    }


    // localhost:5555/micro1/api/v1/ms1/getmicro

    @GetMapping("/m1")
    public String getMicro(){
        return "Running Micro-1";
    }
}
