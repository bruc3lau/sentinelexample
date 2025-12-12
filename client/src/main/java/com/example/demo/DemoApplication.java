package com.example.demo;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@EnableDiscoveryClient
public class DemoApplication {

    public static void main(String[] args) {
        System.setProperty("project.name", "sentinel-demo-client");
        SpringApplication.run(DemoApplication.class, args);
    }

    @RestController
    class TestController {

        @GetMapping("/hello")
        @SentinelResource("hello")
        public String hello() {
            return "Hello Sentinel!";
        }
    }
}
