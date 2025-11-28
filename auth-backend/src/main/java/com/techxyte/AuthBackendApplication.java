package com.techxyte;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.techxyte")  // Add this line!
public class AuthBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthBackendApplication.class, args);
    }
}