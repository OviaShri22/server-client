package com.example.eurekaclient1.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("a1")
public class EController {
	@Autowired
	private RestTemplate rt;
	@Autowired
	private Einterface ob;
	@GetMapping("/e1")
	public String s1()
	{
		String url = "http://localhost:7004/c1/m";
		return rt.getForObject(url,String.class);
	}
	@GetMapping("/e2")
	public ResponseEntity<String> s2()
	{
		return ob.f1();
	}
	@GetMapping("/e3")
	public List<StudentEntity> s3()
	{
		return ob.f2();
	}
//	@GetMapping("/e4/{id}")
//	public Optional<StudentEntity> s4(@PathVariable int id)
//	{
//		return ob.f3(id);)
//	}
} 