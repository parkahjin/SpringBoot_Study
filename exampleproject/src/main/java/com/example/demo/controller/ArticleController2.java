package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleController2 {
	
	@GetMapping("/example2")
	public String newArticleForm() {
		return "/articles2/new2";
	}

}
