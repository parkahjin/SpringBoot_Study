package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Comments;

public interface CommentsRepository extends JpaRepository<Comments, Long>{

	// 특정 게시글의 모든 댓글 조회
	@Query(value = "select * from comments where article_id = :articleId", nativeQuery = true)
	List<Comments> findByArticleId(@Param("articleId") Long articleid);
	
	// 특정 닉네임의 모든 댓글 조회
	@Query(value = "SELECT * FROM comments WHERE nickname = :nickname", nativeQuery = true)
	List<Comments> findByNickname(@Param("nickname") String nickname);
	
	
}
