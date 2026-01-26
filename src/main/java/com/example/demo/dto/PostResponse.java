package com.example.demo.dto;

import com.example.demo.domain.Post;

import java.time.LocalDateTime;

public record PostResponse(
        Long id,
        String author,
        String title,
        String content,
        LocalDateTime createdAt
) {
    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getId(),
                post.getAuthor(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt()
        );
    }
}
