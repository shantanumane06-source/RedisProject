package com.example.demo.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.PostEntity;
import com.example.demo.repository.PostRepo;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostRepo postRepository;

    @PostMapping
    public PostEntity createPost(@RequestBody PostEntity post) {
        post.setCreated(LocalDateTime.now());
        return postRepository.save(post);
    }
}
