package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.entity.Articles;
import com.example.demo.service.ArticlesService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class ArticlesController {

	@Autowired
	private ArticlesService articlesService;
	
	@ResponseBody
	@GetMapping("/articles")
	public List<Articles> articlesApi() {
		return articlesService.getArticlesApi();
	}
	
	
	
}
