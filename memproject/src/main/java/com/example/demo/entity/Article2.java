package com.example.demo.entity;

import jakarta.persistence.Id;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor

@NoArgsConstructor

@ToString

@Data

@Entity
public class Article2 {

	@Id // 엔티티의 대푯값 지정
	@GeneratedValue // 자동 생성 기능 추가(숫자가 자동으로 매겨짐)-> 일련번호
	private Long Id;
	
	@Column
	private String userId;
	
	@Column
	private String email;
	
	@Column
	private String passwd;
	
	@Column
	private String check_passwd;
	
	@Column
	private String gender;
	
	@Column
	private String address;
		
	
}
