package com.sts.springBoot2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sts.springBoot2.service.CalculatorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class CalculatorController {
    
	CalculatorService cs;
	
	@Autowired
	public CalculatorController(CalculatorService cs) {
		this.cs = cs;
	}

	@GetMapping("/")
	String show() {
		return "index";
	}
	
	@PostMapping("/percentage")
	String percentage(@RequestParam String userName, @RequestParam int m1, @RequestParam int m2, @RequestParam int m3, Model m) {
	  double per = CalculatorService.calculate(m1,m2,m3);
		m.addAttribute("name", userName);
		m.addAttribute("per", per);
		return "result";
	}
	
}
