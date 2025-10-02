package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Articles;
import com.example.demo.repository.ArticlesRepository;

@Service
public class ArticlesService {

	@Autowired
	private ArticlesRepository articlesRepository;
	
	public List<Articles> getArticlesApi() {
		return articlesRepository.findAll();
	}
	
}
