package com.example.firstrestservice;

import org.apache.log4j.BasicConfigurator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@EnableWebMvc
@SpringBootApplication(scanBasePackages= {"com.example.firstrestservice","com.example.p1"})
public class FirstrestserviceApplication {

	{
		BasicConfigurator.configure();
	}
	public static void main(String[] args) {
		SpringApplication.run(FirstrestserviceApplication.class, args);
	}

}
