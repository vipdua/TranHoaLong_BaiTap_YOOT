package com.example.blog_api.mapper;

import com.example.blog_api.dto.response.CommentResponse;
import com.example.blog_api.entity.Comment;

public class CommentMapper {

    public static CommentResponse toResponse(Comment c) {
        return CommentResponse.builder()
                .id(c.getId())
                .content(c.getContent())
                .username(c.getUser().getUsername())
                .createdAt(c.getCreatedAt())
                .build();
    }
}