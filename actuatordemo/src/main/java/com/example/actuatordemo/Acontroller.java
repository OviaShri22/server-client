package com.example.actuatordemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
@Controller
@RequestMapping("a1")
public class Acontroller {
	@GetMapping("/hello")
	public String f1()
	{
		return "Helloo";
	}
	@Autowired
	StudentDAO sdao;
	@GetMapping("g1")
	public String f1(Model model , HttpSession s) {
		model.addAttribute("message","Hello Good Morning");
		return "greetings";
	}
	@GetMapping("students")
	public String getStudents(Model model) {
		model.addAttribute("list",sdao.findAll());
		return "student";
	}
}
