package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.dto.ArticleForm;
import com.example.demo.entity.Article;
import com.example.demo.repository.ArticleRepository;

@Service
public class ArticleService {
	@Autowired
	private ArticleRepository articleRepository;
	
	// Articles 리스트 보기 API - get
    public List<Article> listArticle() {	      
      // 1. 모든 데이터 가져오기
      List<Article> articleEntityList = articleRepository.findAll();      
      return articleEntityList;
	   }
    
    
    // Articles 리스트 상세보기 API - get
    public Article getArticleDetail(Long id) {
       Article articleEntity = articleRepository.findById(id).orElse(null);
       return articleEntity;
    }
    
    
    // Articles 리스트 수정 API - patch
    public Article updateArticle(ArticleForm form, Long id) {
       
       // dto를 엔티티로 변환
       Article target = articleRepository.findById(id).orElse(null);
       
       // 기존 데이터 가져오기
       if (form.getTitle() != null) {
           target.setTitle(form.getTitle());
       }
       if (form.getContent() != null) {
           target.setContent(form.getContent());
       }
       
       articleRepository.save(target);
       
       return target;
    }
    
    
    // post - 생성
    @Transactional
	public List<Article> create3(List<ArticleForm> forms) {
    	
        List<Article> savedArticles = new ArrayList<>();
        int i = 0;
        
        // for문을 이용해 리스트에 있는 모든 ArticleForm을 처리
        for (ArticleForm form : forms) {
            Article article = form.toEntity();
            Article savedArticle = articleRepository.save(article);
            savedArticles.add(savedArticle);
            
            i++;
            
            // 👈 특정 조건(두 번째 반복)일 때 강제로 예외 발생
            if (i == 2) {
                // RuntimeException을 발생시키면 트랜잭션이 롤백됨
                throw new RuntimeException("강제 예외 발생! 트랜잭션 롤백 테스트");
            }
            
        }
        
        return savedArticles;
    }
	
	
	// delete - 삭제
	public Article deleteArticle(@PathVariable("id") Long id) { // 메서드 생성 및 null 값 반환
		// 1. 삭제할 대상 가져오기
		Article target = articleRepository.findById(id).orElse(null);
		// 2. 대상 엔티티 삭제하기
		if(target != null) {					// 삭제할 대상이 있는지 확인
			articleRepository.delete(target); 	// delete() 메서드로 대상 삭제
		}
		// 3. 결과 페이지로 리다이렉트 하기
		return target;
	}
	
}
