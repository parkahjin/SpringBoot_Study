package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.Example_Form;
import com.example.demo.entity.Example;
import com.example.demo.repository.ExampleRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class Example_Contoller {
	@Autowired
	private ExampleRepository exampleRepository;
	@GetMapping("/members/member1")
	public String newExample() {
		return "members/member1";
	}
	
@PostMapping("/member1/create")
public String createExample(Example_Form form) {
	log.info(form.toString());
	//System.out.println(form.toString());	
	Example example = form.toEntity();
	
	log.info(example.toString());
	System.out.println(example.toString());
	Example saved = exampleRepository.save(example);
	
	log.info(saved.toString());
	System.out.println(saved.toString());
	
	return "/members/member1";
}

@GetMapping("/members/{id}") // 데이터 조회 요청 접수
public String show(@PathVariable("id") Long id, Model model) {
	// id를 조회해서 데이터 가져오기
	Example exampleEntity=exampleRepository.findById(id).orElse(null);
	
	// model에 데이터 등록하기
	model.addAttribute("example", exampleEntity);
	return "members/show";
}

@GetMapping("/members")
public String index(Model model) {
	// 1. 모든 데이터 가져오기
	List<Example> exampleEntityList = exampleRepository.findAll();
	// 2. 모델에 데이터 등록하기
	model.addAttribute("exampleList", exampleEntityList);
	// 3. 사용자에게 보여 줄 뷰 페이지 설정하기
	return "members/index";
}

}
