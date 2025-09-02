package com.example.demo.dto;

import com.example.demo.entity.Example;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@AllArgsConstructor // 어노테이션 추가 -> 클래스 안쪽의 모든 필드를
					// 매개변수로 하는 생성자를 만드는 어노테이션

@ToString

@Data

public class Example_Form {

	private String name;
	private String password;
    private String gender;
	private String birthday;
	private String mail;
	private String telno;
	private String address;
	
	
	public Example_Form() {
		
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getBirthday() {
		return birthday;
	}

	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getTelno() {
		return telno;
	}

	public void setTelno(String telno) {
		this.telno = telno;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}


	public Example toEntity() {		
		return new Example(null, name, password, gender, birthday, mail, telno, address);
	}

}
