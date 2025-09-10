package com.heartmanuscript;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.function.context.config.ContextFunctionCatalogAutoConfiguration;

@SpringBootApplication(exclude = ContextFunctionCatalogAutoConfiguration.class)
public class HeartmanuscriptApplication {
    public static void main(String[] args) {
        SpringApplication.run(HeartmanuscriptApplication.class, args);
    }
}