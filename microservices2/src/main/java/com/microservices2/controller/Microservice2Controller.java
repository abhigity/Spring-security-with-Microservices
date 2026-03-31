package com.microservices2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class Microservice2Controller {

    @Autowired
    private Client client;


    //provide token of user with valid user to access this endpoint
    //localhost:5555/micro2/getmicro2

    //localhost:8082/getmicro2
    @GetMapping("/getmicro2")
    public String getMicro2(){
        return client.getMicro();
    }



    //provide token of user with role "ADMIN" to access this endpoint
    //localhost:5555/micro2/secure-api

    //localhost:8082/secure-api
    @GetMapping("/secure-api")
    public String getMicroSecure(@RequestHeader("Authorization") String token){
        return client.getData(token);
    }



    //localhost:5555/micro2/message

    //localhost:8082/message
    @GetMapping("/message")
    public String getInfo(){
        return "From Microservice-2";
    }

}

