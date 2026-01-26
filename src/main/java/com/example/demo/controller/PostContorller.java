package com.example.demo.controller;

import com.example.demo.domain.Post;
import com.example.demo.dto.PostCreateRequest;
import com.example.demo.dto.PostResponse;
import com.example.demo.dto.PostUpdateRequest;
import com.example.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostContorller {
    private final PostService postService;

    @PostMapping
    public Long createPost(@RequestBody PostCreateRequest request) {
        Post post = new Post(
                request.author(),
                request.password(),
                request.title(),
                request.content()
        );
        return postService.wirtePost(post);
    }

    @GetMapping
    public List<PostResponse> getAllPosts() {
        return postService.getAllPosts().stream()
                .map(PostResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public PostResponse getPostDetail(@PathVariable Long id) {
        Post post = postService.getPostDetail(id);
        return PostResponse.from(post);
    }

    @PutMapping("/{id}")
    public String updatePost(@PathVariable Long id, @RequestBody PostUpdateRequest request) {
        postService.updatePost(
                id,
                request.password(),
                request.newTitle(),
                request.newContent()
        );
        return "Success Update.";
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id, @RequestParam String password) {
        postService.deletePost(id, password);
        return "Success Delete.";
    }
}
