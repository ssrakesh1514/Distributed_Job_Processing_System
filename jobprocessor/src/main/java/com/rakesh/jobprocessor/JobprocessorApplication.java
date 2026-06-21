package com.rakesh.jobprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
@EnableAsync
@SpringBootApplication
@EnableScheduling
public class JobprocessorApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobprocessorApplication.class, args);
	}

}


