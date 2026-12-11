package com.deciderhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DeciderHubApplication {
    public static void main(String[] args) {
        SpringApplication.run(DeciderHubApplication.class, args);
    }
}