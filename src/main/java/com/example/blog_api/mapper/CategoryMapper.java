package com.example.blog_api.mapper;

import com.example.blog_api.dto.response.CategoryResponse;
import com.example.blog_api.entity.Category;

public class CategoryMapper {

    public static CategoryResponse toResponse(Category c) {
        return CategoryResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .slug(c.getSlug())
                .description(c.getDescription())
                .build();
    }
}