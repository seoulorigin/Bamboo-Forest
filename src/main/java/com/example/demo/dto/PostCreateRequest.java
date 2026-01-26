package com.example.demo.dto;

public record PostCreateRequest(
        String author,
        String password,
        String title,
        String content
) { }
