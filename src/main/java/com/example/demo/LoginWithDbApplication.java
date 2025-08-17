package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableJpaRepositories("com.example.demo.repository")
@ComponentScan(basePackages = {"com.example.demo", "com.example.demo.model"})
@EntityScan(basePackages = {"com.example.demo", "com.example.demo.model"})
public class LoginWithDbApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoginWithDbApplication.class, args);
    }
}
