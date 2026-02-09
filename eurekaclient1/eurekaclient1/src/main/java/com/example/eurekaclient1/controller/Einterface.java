package com.example.eurekaclient1.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("http://firstrestservice/c1")

public interface Einterface {
	@GetMapping("/m")
	public ResponseEntity<String> f1();
	@GetMapping("/student")
	public List<StudentEntity> f2();
//	@GetMapping("/student/{id}")//@path variable
//	public Optional<StudentEntity> f3(@PathVariable int id);
}
