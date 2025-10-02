package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.entity.Article;
import com.example.demo.service.ArticleService;

@SpringBootTest
public class ArticleServiceTest {

	@Autowired
	private ArticleService articleService;
	

	@Test
	void testServiceInjection() {
		// 1. 예상 데이터
		Article a = new Article(102L, "수정", "수정");
		Article b = new Article(352L, "수정2", "수정2");
		Article c = new Article(554L, "n3", "n3");
		List<Article> expected = new ArrayList<Article>(Arrays.asList(a, b, c));
		
		// 2. 실제 데이터
		List<Article> articles = articleService.listArticle();
		
		// 3. 비교 및 검증
		assertEquals(expected.toString(), articles.toString());
	}
	
}
