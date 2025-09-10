package com.baitapRestful.demobaitaprestful.config;

import com.baitapRestful.demobaitaprestful.service.GreetingBaiSauService;
import com.baitapRestful.demobaitaprestful.service.GreetingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public GreetingBaiSauService greetingBaiSauService() {
        return new GreetingBaiSauService();
    }
}
