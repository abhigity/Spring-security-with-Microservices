package com.microservices2.controller;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("microservices1")
public interface Client {


    @GetMapping("/api/v1/ms1/m1")
    public String getMicro();


    @GetMapping("/api/v1/ms1/message")
    public String getData(@RequestHeader("Authorization") String token);

}
