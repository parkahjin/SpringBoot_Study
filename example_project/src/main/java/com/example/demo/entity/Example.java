package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;
@AllArgsConstructor

@NoArgsConstructor

@ToString

@Entity
public class Example {

	@Id
	@GeneratedValue
	private Long id;
	
	@Column
	private String name;

	@Column
	private String password;
	
	@Column
	private String gender;
	
	@Column
	private String birthday;
	
	@Column
	private String mail;
	
	@Column
	private String telno;
	
	@Column
	private String address;
	
	
	
}







