package com.example.blog_api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Integer id;
    private String content;
    private String username;
    private LocalDateTime createdAt;
}