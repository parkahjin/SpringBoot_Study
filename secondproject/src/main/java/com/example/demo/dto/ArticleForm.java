package com.example.demo.dto;

import com.example.demo.entity.Article;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor

@NoArgsConstructor
@ToString

@Data

public class ArticleForm {

	private Long id; // edit form에 hidden으로 id를 설정했으므로
	private String title; // 제목을 받을 필드
	private String content; // 내용을 받을 필드
	
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	
	public Article toEntity() {
		
		return new Article(null, title, content);
	}


}
