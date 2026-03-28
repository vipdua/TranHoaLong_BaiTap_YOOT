package com.example.blog_api.mapper;

import com.example.blog_api.dto.response.BlogResponse;
import com.example.blog_api.entity.Blog;

public class BlogMapper {

    public static BlogResponse toResponse(Blog blog) {
        BlogResponse res = new BlogResponse();
        res.setId(blog.getId());
        res.setTitle(blog.getTitle());
        res.setContent(blog.getContent());
        res.setSlug(blog.getSlug());
        res.setStatus(blog.getStatus().name());
        return res;
    }
}