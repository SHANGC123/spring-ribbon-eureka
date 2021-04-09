package com.example.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@EnableDiscoveryClient     // 该注解会根据配置文件中的地址，将服务自身注册到服务注册中心
@SpringBootApplication
public class RibbonServiceBApplication {

    public static void main(String[] args) {
        SpringApplication.run(RibbonServiceBApplication.class, args);
    }

}
