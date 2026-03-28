package com.example.blog_api.dto.response;

import lombok.Data;

@Data
public class BlogResponse {
    private Integer id;
    private String title;
    private String content;
    private String slug;
    private String status;
}