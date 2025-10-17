package com.example;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class PaviLab5Application extends SpringBootServletInitializer
{

	public static void main(String[] args) {
		SpringApplication.run(PaviLab5Application.class, args);
		System.out.println("pavi running...");
	}

}
