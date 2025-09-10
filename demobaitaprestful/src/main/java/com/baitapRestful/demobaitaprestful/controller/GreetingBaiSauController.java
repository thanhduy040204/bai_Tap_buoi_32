package com.baitapRestful.demobaitaprestful.controller;

import com.baitapRestful.demobaitaprestful.service.GreetingBaiSauService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingBaiSauController {

    private final GreetingBaiSauService greetingBaiSauService;

    public GreetingBaiSauController(GreetingBaiSauService greetingBaiSauService) {
        this.greetingBaiSauService = greetingBaiSauService;
    }
    @GetMapping("/greetbaisau")
    public String greet(@RequestParam String name  ) {
        return greetingBaiSauService.greet(name);
    }
}
