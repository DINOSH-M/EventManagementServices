package com.dino.organizer_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.dino.organizer_service")
public class OrganizerServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(OrganizerServiceApplication.class, args);
	}
}
