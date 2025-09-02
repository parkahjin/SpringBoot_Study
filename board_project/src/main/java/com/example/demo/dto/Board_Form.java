package com.example.demo.dto;

public class Board_Form {

	private String title;
	private String content;
	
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
	

	public Board_Form() {
		
	}

	public Board_Form(String title, String content) {
		this.title = title;
		this.content = content;
	}

	@Override
	public String toString() {
		return "Board_Form [title=" + title + ", content=" + content + "]";
	}
	
	
	
	
	
}
