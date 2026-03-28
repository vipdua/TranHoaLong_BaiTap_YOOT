package com.example.blog_api.controller;

import com.example.blog_api.dto.request.CommentRequest;
import com.example.blog_api.dto.response.CommentResponse;
import com.example.blog_api.entity.*;
import com.example.blog_api.mapper.CommentMapper;
import com.example.blog_api.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/blogs")
public class CommentController {

    private final CommentService commentService;
    private final BlogService blogService;
    private final UserService userService;

    public CommentController(CommentService commentService,
                             BlogService blogService,
                             UserService userService) {
        this.commentService = commentService;
        this.blogService = blogService;
        this.userService = userService;
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<CommentResponse> createComment(@PathVariable Integer id,
                                                         @RequestBody CommentRequest req) {

        Blog blog = blogService.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userService.findByUsername(username);

        Comment comment = new Comment();
        comment.setContent(req.getContent());
        comment.setBlog(blog);
        comment.setUser(user);
        comment.setStatus(CommentStatus.VISIBLE);
        comment.setCreatedAt(LocalDateTime.now());

        return ResponseEntity.ok(CommentMapper.toResponse(commentService.save(comment)));
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Integer id) {

        List<CommentResponse> result = commentService.getVisibleComments(id)
                .stream()
                .map(CommentMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}