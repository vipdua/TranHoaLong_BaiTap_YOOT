package com.example.blog_api.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponse {
    private Integer id;
    private String username;
    private String email;
}