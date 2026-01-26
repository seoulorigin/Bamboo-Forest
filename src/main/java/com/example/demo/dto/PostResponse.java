package com.example.demo.dto;

import java.time.LocalDateTime;

public record PostReponse(
        Long id,
        String author,
        String title,
        String content,
        LocalDateTime createdAt
) {
    public static PostReponse from(P)
}
