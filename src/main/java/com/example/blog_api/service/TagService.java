package com.example.blog_api.service;

import com.example.blog_api.entity.Tag;

import java.util.Set;

public interface TagService {
    Set<Tag> findAllByIds(Set<Integer> ids);
}