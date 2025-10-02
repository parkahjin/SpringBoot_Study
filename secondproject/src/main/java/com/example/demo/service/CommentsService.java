package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Article;
import com.example.demo.entity.Comments;
import com.example.demo.repository.ArticleRepository;
import com.example.demo.repository.CommentsRepository;

@Service   

public class CommentsService {

	@Autowired
	private CommentsRepository commentsRepository;
	
	@Autowired
	private ArticleRepository articleRepository;

	public List<CommentsDto> comments(Long articleId) {
		/*
		 * // 1. 댓글 조회 List<Comments> comments =
		 * commentsRepository.findByArticleId(articleId);
		 * 
		 * // 2. 엔티티 -> DTO 변환 List<CommentsDto> dtos = new ArrayList<CommentsDto>();
		 * for (int i=0; i < comments.size(); i++) { // 조회한 댓글 엔티티 수만큼 반복하기 Comments c =
		 * comments.get(i); // 조회한 댓글 엔티티 하나씩 가져오기 CommentsDto dto =
		 * CommentsDto.createCommentsDto(c); // 엔티티를 Dto로 변환 dtos.add(dto); // 변환한 Dto를
		 * dtos 리스트에 삽입 }
		 */
		
		// 3. 결과 반환
		return commentsRepository.findByArticleId(articleId)   			   // 댓글 엔티티 목록 조회
				.stream()												  // 댓글 엔티티 목록을 스트림으로 변환
				.map(comments-> CommentsDto.createCommentsDto(comments)) // 엔티티를 DTO로 매핑
				.collect(Collectors.toList());					        // 스트림을 리스트로 변환
	}
	
	@Transactional
	public CommentsDto create(Long articleId, CommentsDto dto) {
		// 1. 게시글 조회 및 예외 발생
		Article article = articleRepository.findById(articleId) // 부모 게시글 가져오기
				.orElseThrow(()-> new IllegalArgumentException("댓글 생성 실패! 대상 게시글이 없습니다."));
		// 2. 댓글 엔티티 생성
		Comments comments = Comments.createComments(dto, article);
		// 3. 댓글 엔티티를 DB에 저장
		Comments created = commentsRepository.save(comments);
		// 4. DTO로 변환해 반환
		return CommentsDto.createCommentsDto(created);
	}
	
	@Transactional
	public CommentsDto update(Long id, CommentsDto dto) {
		// 1. 댓글 조회 및 예외 발생
		Comments target = commentsRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("댓글 수정 실패! 대상 댓글이 없습니다."));
		// 2. 댓글 수정
		target.patch(dto);
		// 3. DB로 갱신
		Comments updated = commentsRepository.save(target);
		// 4. 댓글 엔티티를 DTO로 변환 및 반환
		return CommentsDto.createCommentsDto(updated);
	}

	@Transactional
	public CommentsDto delete(Long id) {
		// 1. 댓글 조회 및 예외 발생
		Comments target = commentsRepository.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("댓글 삭제 실패! 대상이 없습니다."));
		// 2. 댓글 삭제
		commentsRepository.delete(target);
		// 3. 삭제 댓글을 DTO로 변환 및 반환		
		return CommentsDto.createCommentsDto(target);
	}
	
	
	
}
