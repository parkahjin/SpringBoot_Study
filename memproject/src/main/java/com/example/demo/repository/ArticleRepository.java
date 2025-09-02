package com.example.demo.repository;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.Article2;

public interface ArticleRepository extends CrudRepository<Article2, Long>{
@Override
ArrayList<Article2> findAll();
}
