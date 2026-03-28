package com.example.blog_api.service;

import com.example.blog_api.entity.Comment;

import java.util.List;
import java.util.Optional;

public interface CommentService {

    Comment save(Comment comment);

    Optional<Comment> findById(Integer id);

    List<Comment> getVisibleComments(Integer blogId);
}