package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CommentEntity {

	@Id
	@GeneratedValue
	private Long id;
	
	private Long postId;
	private Long authorId;
	
	private String content;
	private int depthLevel;
	
	private LocalDateTime createdAt;
}
