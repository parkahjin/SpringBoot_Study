package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Articles;

@Repository
public interface ArticlesRepository extends CrudRepository<Articles, Long>{

	@Override
	@Query(value="select id, title, content from articles order by id", nativeQuery = true)
	List<Articles> findAll();
	
}
