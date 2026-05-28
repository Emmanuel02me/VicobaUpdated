package com.example.vicoba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
public class VicobaApplication {

    public static void main(String[] args) {
        SpringApplication.run(VicobaApplication.class, args);
    }
}