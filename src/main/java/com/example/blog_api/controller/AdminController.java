package com.example.blog_api.controller;

import com.example.blog_api.dto.request.CategoryRequest;
import com.example.blog_api.dto.response.BlogResponse;
import com.example.blog_api.entity.*;
import com.example.blog_api.mapper.BlogMapper;
import com.example.blog_api.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final CategoryService categoryService;
    private final BlogService blogService;
    private final UserService userService;
    private final CommentService commentService;

    public AdminController(CategoryService categoryService,
                           BlogService blogService,
                           UserService userService,
                           CommentService commentService) {
        this.categoryService = categoryService;
        this.blogService = blogService;
        this.userService = userService;
        this.commentService = commentService;
    }

    // ================= CATEGORY =================

    @PostMapping("/categories")
    public ResponseEntity<?> createCategory(@RequestBody CategoryRequest req) {

        Category c = new Category();
        c.setName(req.getName());
        c.setSlug(req.getSlug());
        c.setDescription(req.getDescription());

        Category saved = categoryService.save(c);

        return ResponseEntity.ok(saved.getId());
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable int id,
                                            @RequestBody CategoryRequest req) {

        Category c = categoryService.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        c.setName(req.getName());
        c.setSlug(req.getSlug());
        c.setDescription(req.getDescription());

        categoryService.save(c);

        return ResponseEntity.ok("Category updated");
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable int id) {
        categoryService.deleteById(id);
        return ResponseEntity.ok("Category deleted");
    }

    @PutMapping("/blogs/{id}/publish")
    public ResponseEntity<BlogResponse> publish(@PathVariable int id) {

        Blog blog = blogService.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found"));

        blog.setStatus(BlogStatus.PUBLISHED);

        Blog saved = blogService.save(blog);

        return ResponseEntity.ok(BlogMapper.toResponse(saved));
    }

    @PutMapping("/users/{id}/role")
    public ResponseEntity<?> changeRole(@PathVariable int id,
                                        @RequestParam String roleName) {

        User user = userService.findById(id);
        Role role = userService.findRoleByName(roleName);

        user.setRole(role);
        userService.save(user);

        return ResponseEntity.ok("Role updated");
    }

    @PutMapping("/comments/{id}/hide")
    public ResponseEntity<?> hideComment(@PathVariable int id) {

        Comment comment = commentService.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        comment.setStatus(CommentStatus.HIDDEN);
        commentService.save(comment);

        return ResponseEntity.ok("Comment hidden");
    }
}