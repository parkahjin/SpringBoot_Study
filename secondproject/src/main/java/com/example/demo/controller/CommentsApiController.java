package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CommentsDto;
import com.example.demo.service.CommentsService;

@RestController

public class CommentsApiController {
	@Autowired
	private CommentsService commentsService;
	
	// 1. Id로 댓글 조회
	@GetMapping("/api/articles/{articleId}/comments")
	public ResponseEntity<List<CommentsDto>> comments(@PathVariable("articleId") Long articleId) {
		// 서비스에 위임
		List<CommentsDto> dtos = commentsService.comments(articleId);
		
		// 결과에 응답
		return ResponseEntity.status(HttpStatus.OK).body(dtos);
	}
	
	// 2. 댓글 생성
	@PostMapping("/api/articles/{articleId}/comments")
	public ResponseEntity<CommentsDto> create(@PathVariable("articleId") Long articleId, @RequestBody CommentsDto dto) {
		// 서비스에 위임
		CommentsDto createdDto = commentsService.create(articleId, dto);
		
		// 결과에 응답
		return ResponseEntity.status(HttpStatus.OK).body(createdDto);
	}
		
	// 3. 댓글 수정
	@PatchMapping("/api/comments/{id}")
	public ResponseEntity<CommentsDto> update(@PathVariable("id") Long id, @RequestBody CommentsDto dto) {
		// 서비스에 위임
		CommentsDto updateDto = commentsService.update(id, dto);
		
		// 결과 응답
		return ResponseEntity.status(HttpStatus.OK).body(updateDto);
	}
	
	// 4. 댓글 삭제
	@DeleteMapping("/api/comments/{id}")
	public ResponseEntity<CommentsDto> delete(@PathVariable("id") Long id) {
		// 서비스에 위임
		CommentsDto deletedDto = commentsService.delete(id);
		
		// 결과 응답
		return ResponseEntity.status(HttpStatus.OK).body(deletedDto);
	}
	
	
	
	
}
