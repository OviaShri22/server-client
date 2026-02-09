package com.example.eurekaclient1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@SpringBootApplication
@EnableFeignClients
public class Eurekaclient1Application {
	@Bean
	public RestTemplate f1()
	{
		return new RestTemplate();
	}
	public static void main(String[] args) {
		SpringApplication.run(Eurekaclient1Application.class, args);
	}

}
