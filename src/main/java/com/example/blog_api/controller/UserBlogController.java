package com.example.blog_api.controller;

import com.example.blog_api.dto.response.BlogResponse;
import com.example.blog_api.entity.Blog;
import com.example.blog_api.entity.User;
import com.example.blog_api.mapper.BlogMapper;
import com.example.blog_api.service.BlogService;
import com.example.blog_api.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/my/blogs")
public class UserBlogController {

    private final BlogService blogService;
    private final UserService userService;

    public UserBlogController(BlogService blogService, UserService userService) {
        this.blogService = blogService;
        this.userService = userService;
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public List<BlogResponse> myBlogs() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userService.findByUsername(username);

        return blogService.getMyBlogs(user.getId())
                .stream()
                .map(BlogMapper::toResponse)
                .toList();
    }
}