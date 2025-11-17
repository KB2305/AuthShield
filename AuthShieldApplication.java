package com.authshield.AuthShield;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.authshield.AuthShield.Info;
import com.authshield.AuthShield.OpenAPIDefinition;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "AuthShield API", version = "1.0", description = "Secure Authentication and Payment Simulation"))
public class AuthShieldApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthShieldApplication.class, args);
    }
}

