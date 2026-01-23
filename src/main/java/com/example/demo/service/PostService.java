package com.example.demo.service;

import com.example.demo.domain.Post;
import com.example.demo.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.channels.IllegalChannelGroupException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    // 1. 게시물 작성
    @Transactional
    public Long wirtePost(Post post) {
        postRepository.save(post);
        return post.getId();
    }

    // 2-1. 글 전체 조회
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // 2-2. 글 상세 조회
    public Post getPostDetail(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Can't find id: " + id));
    }

    // 3. 글 수정
    @Transactional
    public void updatePost(Long id, String inputPassword, String newTitle, String newContent) {
        Post post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Can't find post"));

        if (!post.getPassword().equals(inputPassword))
            throw new IllegalArgumentException("wrong password");

        post.changeTitle(newTitle);
        post.changeContent(newContent);
    }

    // 4. 글 삭제
    @Transactional
    public void deletePost(Long id, String inputPassword) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Can't find post"));

        if (!post.getPassword().equals(inputPassword))
            throw new IllegalArgumentException("Wrong password");

        postRepository.delete(post);
    }
}
