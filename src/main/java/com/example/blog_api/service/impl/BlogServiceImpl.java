package com.example.blog_api.service.impl;

import com.example.blog_api.entity.Blog;
import com.example.blog_api.entity.BlogStatus;
import com.example.blog_api.repository.BlogRepository;
import com.example.blog_api.service.BlogService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogServiceImpl implements BlogService {
    private final BlogRepository blogRepository;

    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<Blog> findAll() {
        return blogRepository.findAll();
    }

    public Optional<Blog> findById(Integer id) {
        return blogRepository.findById(id);
    }

    public List<Blog> findByTitle(String title) {
        return blogRepository.findByTitleLike(title);
    }

    public Blog save(Blog blog) {
        return blogRepository.save(blog);
    }

    public void delete(Integer id) {
        blogRepository.deleteById(id);
    }

    @Override
    public List<Blog> findPublished() {
        return blogRepository.findByStatus(BlogStatus.PUBLISHED);
    }

    @Override
    public Optional<Blog> findBySlug(String slug) {
        return blogRepository.findBySlug(slug);
    }

    @Override
    public List<Blog> getMyBlogs(Integer userId) {
        return blogRepository.findByAuthor_Id(userId);
    }
}