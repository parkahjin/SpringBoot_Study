package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.Board_Form;

@Controller
public class Board_Controller {
	@GetMapping("/board/board")
		public String newBoardForm() {
		return "board/board";
	}
	
	@PostMapping("/board/create")
	public String createBoard(Board_Form form) {
		System.out.println(form.toString());
		return "board/board";  
	}
}
