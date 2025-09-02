package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.ArticleForm;
import com.example.demo.entity.Article2;
import com.example.demo.repository.ArticleRepository;

import lombok.extern.slf4j.Slf4j;



@Slf4j // 로깅 기능을 위한 어노테이션 추가
@Controller // 이 클래스가 controller 임을 선언
public class ArticleController {
	@Autowired
	private ArticleRepository articleRepository;
	@GetMapping("/articles/new") // url 요청 접수
	public String newArticleForm(Model model) { //메서드 작성
		
		return "articles/new";
	}
	
	@PostMapping("/articles/create") // url 요청 접수
	public String createArticle(ArticleForm form) { // 메서드 생성 및 반환값 작성
		log.info(form.toString());
		//System.out.println(form.toString());
		
		// 1. DTO를 엔티티로 변환
		Article2 article=form.toEntity();
		log.info(article.toString());
		//System.out.println(article.toString());
		
		// 2. 리파지터리로 엔티티를 DB에 저장
		Article2 saved=articleRepository.save(article); // article 엔티티를 저장해 saved 객체에 반환
		log.info(saved.toString());
		//System.out.println(saved.toString());
		
		return "redirect:/articles/"+saved.getId();
	}
	
	@GetMapping("/articles/{Id}") // 데이터 조회 요청 접수
	public String show(@PathVariable("Id") Long Id, Model model) { // 매개변수로 Id 받아오기
		Article2 articleEntity = articleRepository.findById(Id).orElse(null);
		
		//model에 데이터 등록하기
		model.addAttribute("article2", articleEntity); // article이라는 이름으로 articleEntity 객체 등록
		return "articles/show"; // show 라는 뷰 페이지로 반환
		
	}
	
	@GetMapping("/articles")
	public String index(Model model) {
		// 1. 모든 데이터 가져오기
		List<Article2> articleEntityList = articleRepository.findAll();
		// 2. 모델에 데이터 등록하기
	log.info("errrr1 : "+articleEntityList);
		model.addAttribute("articleList", articleEntityList); 
		// 3. 사용자에게 보여 줄 뷰 페이지 설정하기
		return "articles/index";
	}
	
	@GetMapping("/articles/login") // url 요청 접수
	public String loginForm() { // 메서드 작성
	    return "articles/login"; // 'articles/login.mustache' 뷰 파일로 이동
	}
	
	
	@GetMapping("/articles/{Id}/edit")
	public String edit(@PathVariable("Id") Long Id, Model model) {
		// DB에서 수정할 데이터 가져오기
		Article2 articleEntity = articleRepository.findById(Id).orElse(null);
		log.info("errrr1 : "+articleEntity);
		// 모델에 데이터 등록하기
		model.addAttribute("article", articleEntity); // articleEntity를 article로 등록
		log.info("errrr2222 : "+articleEntity.getId());
		//view 페이지 설정하기
		return "articles/edit";
	}
	
	
	@PostMapping("articles/update")
	public String update(ArticleForm form) {
		log.info(form.toString());
		// 1. DTO를 엔티티로 변환하기
		Article2 articleEntity=form.toEntity(); // DTO(form)을 엔티티로 변환
		log.info(articleEntity.toString()); // 엔티티로 잘 변환되었는지 로그
		// 2-1 DB에서 기존 데이터 가져오기
		Article2 target = articleRepository.findById(articleEntity.getId()).orElse(null);
		// 2-2 기존 데이터를 갱신하기
		if(target != null) {
			articleRepository.save(articleEntity); // 데이터 갱신
		}
		return "redirect:/articles/" + articleEntity.getId();
	}
	
	
	
	@GetMapping("/articles/{Id}/delete") // url 요청 접수
	public String delete(@PathVariable("Id") Long Id, RedirectAttributes rttr) {
		log.info("삭제 요청이 들어 왔습니다.");
		// 1. 삭제할 대상 가져오기
		Article2 target = articleRepository.findById(Id).orElse(null);
		log.info(target.toString());
		// 2. 대상 엔티티 삭제하기
		if(target != null) {					// 삭제할 대상이 있는지 확인
			articleRepository.delete(target); 	// delete() 메서드로 대상 삭제
			rttr.addFlashAttribute("msg", "삭제됐습니다.");
		}
		return "redirect:/articles";
	}
	
	
}
