package com.example.blog_api.dto.request;

import com.example.blog_api.entity.BlogStatus;
import com.example.blog_api.entity.Blog;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UpdateBlogRequest {
    private String title;
    private String slug;
    private String summary;
    private String content;
    private BlogStatus status;
    private LocalDateTime publishedAt;
    private Integer categoryId;
    private Set<Integer> tagIds;
}
