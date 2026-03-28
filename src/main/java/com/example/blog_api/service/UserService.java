package com.example.blog_api.service;

import com.example.blog_api.entity.Role;
import com.example.blog_api.entity.User;

public interface UserService {
    User findByUsername(String username);

    User findById(Integer id);

    Role findRoleByName(String name);

    User save(User user);
}