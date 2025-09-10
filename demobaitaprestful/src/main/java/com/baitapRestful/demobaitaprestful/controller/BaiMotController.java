package com.baitapRestful.demobaitaprestful.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class BaiMotController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello Spring Boot!";
    }

}

