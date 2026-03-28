package com.example.blog_api.controller;

import com.example.blog_api.dto.request.CreateBlogRequest;
import com.example.blog_api.dto.request.UpdateBlogRequest;
import com.example.blog_api.entity.*;
import com.example.blog_api.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.example.blog_api.dto.response.BlogResponse;
import com.example.blog_api.mapper.BlogMapper;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/my/blogs")
public class BlogController {

    private final BlogService blogService;
    private final SlugService slugService;
    private final UserService userService;
    private final CategoryService categoryService;
    private final TagService tagService;

    public BlogController(BlogService blogService,
                          SlugService slugService,
                          UserService userService,
                          CategoryService categoryService,
                          TagService tagService) {
        this.blogService = blogService;
        this.slugService = slugService;
        this.userService = userService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    @GetMapping("{slug}")
    public ResponseEntity<BlogResponse> getBySlug(@PathVariable String slug) {
        return blogService.findBySlug(slug)
                .map(blog -> ResponseEntity.ok(BlogMapper.toResponse(blog)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("search")
    public ResponseEntity<List<BlogResponse>> findByTitle(@RequestParam String title) {

        List<BlogResponse> result = blogService.findByTitle(title)
                .stream()
                .map(BlogMapper::toResponse)
                .toList();

        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<BlogResponse> createBlog(@RequestBody CreateBlogRequest blog) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userService.findByUsername(username);

        Blog item = new Blog();
        item.setTitle(blog.getTitle());
        item.setContent(blog.getContent());
        item.setSlug(slugService.toSlug(blog.getTitle()));
        item.setStatus(BlogStatus.DRAFT);
        item.setPublishedAt(blog.getPublishedAt());
        item.setCreatedAt(LocalDateTime.now());
        item.setUpdatedAt(LocalDateTime.now());

        item.setAuthor(user);

        Category category = categoryService.findById(blog.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        item.setCategory(category);

        item.setTags(tagService.findAllByIds(blog.getTagIds()));

        Blog saved = blogService.save(item);

        return ResponseEntity.ok(BlogMapper.toResponse(saved));
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("{id}")
    public ResponseEntity<BlogResponse> updateBlog(@PathVariable int id,
                                                   @RequestBody UpdateBlogRequest blog) {

        Blog item = blogService.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found"));

        item.setTitle(blog.getTitle());
        item.setContent(blog.getContent());
        item.setSlug(blog.getSlug());
        item.setStatus(blog.getStatus());
        item.setPublishedAt(blog.getPublishedAt());
        item.setUpdatedAt(LocalDateTime.now());

        Category category = categoryService.findById(blog.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        item.setCategory(category);

        item.setTags(tagService.findAllByIds(blog.getTagIds()));

        Blog saved = blogService.save(item);

        return ResponseEntity.ok(BlogMapper.toResponse(saved));
    }

    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteBlog(@PathVariable int id) {
        blogService.delete(id);
        return ResponseEntity.ok().build();
    }
}