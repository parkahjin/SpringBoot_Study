package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class samplecontroller {

	@GetMapping("/")
	public String index() {
		return "HelloWorld";
	}
	
	@GetMapping("/hi")
	public String index1() {
		return "Hi HelloWorld";
	}
	
	@GetMapping("/bye")
	public String index2() {
		return "Bye HelloWorld";
	}
	
}
