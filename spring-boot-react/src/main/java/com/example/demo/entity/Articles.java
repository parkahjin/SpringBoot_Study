package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@Data // (@AllArgsConstructor, @ToStringdms @Data 안에 포함되어 있음)
@Entity
public class Articles {

	@Id // 엔티티의 대표값 지정
	@GeneratedValue // 자동 생성 기능 추가(숫자가 자동으로 매겨짐)
	private Long id;
	
	@Column // title 필드 선언, DB테이블의 title 열과 연결됨
	private String title;
	
	@Column // content 필드 선언, DB 테이블의 content 열과 연결됨
	private String content;
	
	public Articles(String title, String content) {
		this.title = title;
		this.content = content;
	}
}
