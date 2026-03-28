package com.example.blog_api.dto.request;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class CreateBlogRequest {
    private String title;
    private String summary;
    private String content;
    private LocalDateTime publishedAt;
    private Integer categoryId;
    private Set<Integer> tagIds;
}