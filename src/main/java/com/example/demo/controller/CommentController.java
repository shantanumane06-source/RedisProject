package com.example.demo.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.CommentEntity;
import com.example.demo.repository.CommentRepo;
import com.example.demo.service.GuardrailService;
import com.example.demo.service.ViralityService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepo commentRepository;
    private final GuardrailService guardrailService;
    private final ViralityService viralityService;

    @PostMapping("/api/posts/{postId}/comments")
    public ResponseEntity<?> addComment(@PathVariable Long postId,
                                        @RequestBody CommentEntity comment) {

        boolean allowed = guardrailService.allowBotReply(
                postId,
                comment.getAuthorId(),
                1L,
                comment.getDepthLevel()
        );

        if (!allowed) {
            return ResponseEntity.status(429).body("Blocked by guardrails");
        }

        comment.setCreatedAt(LocalDateTime.now());
        commentRepository.save(comment);

        viralityService.updateScore(postId, "COMMENT");

        return ResponseEntity.ok(comment);
    }
}
