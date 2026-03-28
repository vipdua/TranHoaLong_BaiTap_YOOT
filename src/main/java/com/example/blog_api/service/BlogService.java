package com.example.blog_api.service;

import com.example.blog_api.entity.Blog;

import java.util.List;
import java.util.Optional;

public interface BlogService {

    List<Blog> findAll();

    Optional<Blog> findById(Integer id);

    List<Blog> findByTitle(String title);

    Blog save(Blog blog);

    void delete(Integer id);

    List<Blog> findPublished();

    Optional<Blog> findBySlug(String slug);

    List<Blog> getMyBlogs(Integer userId);

}
