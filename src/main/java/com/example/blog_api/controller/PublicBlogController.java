package com.example.blog_api.controller;

import com.example.blog_api.dto.response.BlogResponse;
import com.example.blog_api.entity.Blog;
import com.example.blog_api.mapper.BlogMapper;
import com.example.blog_api.service.BlogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogs")
public class PublicBlogController {

    private final BlogService blogService;

    public PublicBlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    // GET /blogs (chỉ blog đã publish)
    @GetMapping
    public List<BlogResponse> getPublishedBlogs() {
        return blogService.findPublished()
                .stream()
                .map(BlogMapper::toResponse)
                .toList();
    }

    // GET /blogs/{slug}
    @GetMapping("/{slug}")
    public BlogResponse getBySlug(@PathVariable String slug) {
        Blog blog = blogService.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Not found"));

        return BlogMapper.toResponse(blog);
    }
}