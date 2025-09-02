package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@AllArgsConstructor

@NoArgsConstructor

@ToString

@Data
@Entity
public class Article {

	@Id // 엔티티의 대푯값 지정
	@GeneratedValue // 자동 생성 기능 추가(숫자가 자동으로 매겨짐)
	private Long id;
	
	@Column // 필드 선언, DB 테이블의 title 열과 연결됨
	private String title;
	
	@Column // content 필드 선언, DB 테이블의 content 열과 연결됨
	private String content;

	public Article(String title, String content) {
		this.title = title;
		this.content = content;
	}
	
	

	
}
