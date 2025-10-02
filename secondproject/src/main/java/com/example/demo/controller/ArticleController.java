package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.ArticleForm;
import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Article;
import com.example.demo.repository.ArticleRepository;
import com.example.demo.service.CommentsService;

import lombok.extern.slf4j.Slf4j;



@Slf4j // 로깅 기능을 위한 어노테이션 추가
@Controller
public class ArticleController {
		@Autowired
		private ArticleRepository articleRepository;
		@Autowired
		private CommentsService commentsService; // 서비스 객체 주입
		
		@GetMapping("/articles/new") // 원하는 주소 아무거나 입력
		public String newArticleForm() {
			return "articles/new";
		}
		
		@PostMapping("/articles/create")
		public String createArticle(ArticleForm form) {
			log.info(form.toString());
			//System.out.println(form.toString());
			
			// 1. DTO를 엔티티로 변환
			Article article = form.toEntity();
			
			log.info(article.toString());
			System.out.println(article.toString()); // DTO가 엔티티로 잘 변환되는지 확인 출력
			
			// 2. 리파지터리로 엔티티를 DB에 저장
			Article saved = articleRepository.save(article); // article 엔티티를 저장해
															// saved 객체에 반환
			log.info(saved.toString());
			System.out.println(saved.toString()); // article이 DB에 잘 저장되는지 확인 출력);
			return "redirect:/articles/"+saved.getId(); //setter/getter method 만들어야함 @Data
		} 
		
		
		@GetMapping("/articles/{id}")
		public String show(@PathVariable("id") Long id, Model model) { // 데이터 조회 요청 접수
			// 1. id를 조회해서 데이터 가져오기
			Article articleEntity=articleRepository.findById(id).orElse(null);
			List<CommentsDto> commentsDtos = commentsService.comments(id);
			// model에 데이터 등록하기
			model.addAttribute("article", articleEntity); // article이라는 이름으로 articleEntity객체 등록
			model.addAttribute("commentsDtos", commentsDtos); // 댓글 목록 모델에 등록
			return "articles/show";
		}
		
		
		@GetMapping("/articles")
		public String index(Model model) {
			// 1. 모든 데이터 가져오기
			List<Article> articleEntityList = articleRepository.findAll();
			// 2. 모델에 데이터 등록하기
			
			model.addAttribute("articleList", articleEntityList);
			// 3. 사용자에게 보여 줄 뷰 페이지 설정하기	
			return "articles/index";
		}
		
		
		@GetMapping("/articles/{id}/edit") //url 요청 접수
		public String edit(@PathVariable("id") Long id, Model model) {
			// DB에서 수정할 데이터 가져오기
			Article articleEntity = articleRepository.findById(id).orElse(null);
			log.info("errrr1 : "+articleEntity);
			// 모델에 데이터 등록하기
			model.addAttribute("article", articleEntity); // articleEntity를 article로 등록
			
			//view 페이지 설정하기
			return "articles/edit";
		}
		
		@PostMapping("articles/update")
		public String update(ArticleForm form) { // 매개변수로 DTO 받아오기
			log.info(form.toString());
			// 1. DTO를 엔티티로 변환하기
			Article articleEntity=form.toEntity(); // DTO(form)를 엔티티로 변환
			log.info(articleEntity.toString()); // 엔티티로 잘 변환되었는지 로그
			// 2-1 DB에서 기존 데이터 가져오기
			Article target=articleRepository.findById(articleEntity.getId()).orElse(null);
			// 2-2 기존 데이터를 갱신하기
			if(target !=null) {
				articleRepository.save(articleEntity); // 데이터 갱신
			}
			return "redirect:/articles/"+articleEntity.getId();
		}
		
		
//		@GetMapping("/articles/{id}/delete") // url 요청 접수
//		public String delete(@PathVariable("id") Long id, RedirectAttributes rttr) { // 메서드 생성 및 null 값 반환
//			log.info("삭제 요청이 들어 왔습니다.");
//			// 1. 삭제할 대상 가져오기
//			Article target = articleRepository.findById(id).orElse(null);
//			log.info("err111 : "+target.toString());
//			// 2. 대상 엔티티 삭제하기
//			if(target != null) {					// 삭제할 대상이 있는지 확인
//				articleRepository.delete(target); 	// delete() 메서드로 대상 삭제
//				rttr.addFlashAttribute("msg", "삭제됐습니다.");
//			}
//			// 3. 결과 페이지로 리다이렉트 하기
//			return "redirect:/articles";
//		}
		
		
		
		
		
	
}