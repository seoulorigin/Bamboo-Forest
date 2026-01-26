package com.example.demo.dto;

public record PostUpdateRequest(
        String password,
        String newTitle,
        String newContent
) { }
