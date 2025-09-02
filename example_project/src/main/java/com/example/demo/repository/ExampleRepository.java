package com.example.demo.repository;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.Example;

public interface ExampleRepository extends CrudRepository<Example, Long>{

	Example save(Example example);
	
	@Override
	ArrayList<Example> findAll();

}
