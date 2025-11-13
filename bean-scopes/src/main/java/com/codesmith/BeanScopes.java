package com.codesmith;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
public class BeanScopes {
    public static void main(String[] args) {
        SpringApplication.run(BeanScopes.class, args);
    }
}