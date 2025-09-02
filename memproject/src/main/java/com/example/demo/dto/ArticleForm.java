package com.example.demo.dto;

import com.example.demo.entity.Article2;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor

@NoArgsConstructor

@ToString

@Data
public class ArticleForm {
	private Long Id;
	private String userId;
	private String email;
	private String passwd;
	private String check_passwd;
	private String gender;
	private String address;
	
	public Article2 toEntity() {
		return new Article2(Id, userId, email, passwd, check_passwd, gender, address);
	}
	
	
}
