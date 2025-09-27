package com.management.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.management.config.MainConfiguration;


@SpringBootApplication
@Import(MainConfiguration.class)
public class BootstrapApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootstrapApplication.class, args);
		System.out.println("hello");
	}

}

