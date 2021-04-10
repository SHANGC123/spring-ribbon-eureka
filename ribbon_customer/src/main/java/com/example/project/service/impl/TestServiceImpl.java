package com.example.project.service.impl;

import com.example.project.service.TestService;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TestServiceImpl implements TestService {

    @Value("${project.service-url}")
    private static String serviceUrl;

    @Autowired
    private RestTemplate restTemplate;


    // 熔断错误回调方法
    private String fallback(){
        return "Error occurred!";
    }

    @Override
    @HystrixCommand(fallbackMethod = "fallback")
    public String testHello() {
       return restTemplate.getForObject("http://test-service/hello",String.class);
    }
}
