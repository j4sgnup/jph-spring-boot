package com.example.JSONPlaceHolder01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class JsonPlaceHolder01Application {

	public static void main(String[] args) {
		SpringApplication.run(JsonPlaceHolder01Application.class, args);
	}

}
