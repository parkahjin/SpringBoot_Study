package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ArticleForm;
import com.example.demo.entity.Article;
import com.example.demo.service.ArticleService;

import lombok.extern.slf4j.Slf4j;

@Slf4j // 로킹 기능을 위한 어노테이션 추가
@RestController 
public class ArticleApiController {
	
	@Autowired
	private ArticleService articleService;
	
	
   // Articles 리스트 보기 API
   @GetMapping("/api/articles")
   public List<Article> listArticle() {
         
      return articleService.listArticle();
   }
   
   // Articles 리스트 상세보기 API
   @GetMapping("/api/articles/{id}")
   public Article getArticleDetail(@PathVariable("id") Long id) {
      return articleService.getArticleDetail(id);
   }
   
   
   // Articles 리스트 수정 API
   @PatchMapping("/api/articles/update/{id}")
   public Article updateArticle(@RequestBody ArticleForm form, @PathVariable("id") Long id) {
      
      return articleService.updateArticle(form, id);
   }
   
   // Articles 등록 API
   @PostMapping("/api/articles/create")
   public ResponseEntity<List<Article>> createArticle(@RequestBody List<ArticleForm> form) {
	   List<Article> created = articleService.create3(form);
	   return (created != null) ?
			   ResponseEntity.status(HttpStatus.OK).body(created):
			   ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	   
   }
   
   // Delete - 삭제
   @DeleteMapping("/api/articles/{id}/delete") // url 요청 접수
	public Article deleteArticle(@PathVariable("id") Long id) { // 메서드 생성 및 null 값 반환
		// 3. 결과 페이지로 리다이렉트 하기
		return articleService.deleteArticle(id);
	}
   
   
   
}