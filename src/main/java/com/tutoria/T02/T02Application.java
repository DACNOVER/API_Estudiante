package com.tutoria.T02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.domain.EntityScan;



@SpringBootApplication
@Configuration 
@EntityScan(basePackages = {"com.tutoria.T02.models"})
public class T02Application {

	public static void main(String[] args) {
		SpringApplication.run(T02Application.class, args);
		System.out.println("Hola mundo");
	}

}
