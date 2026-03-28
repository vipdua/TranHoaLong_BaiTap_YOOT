package com.example.blog_api.repository;

import com.example.blog_api.entity.Comment;
import com.example.blog_api.entity.CommentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    List<Comment> findByBlog_IdAndStatus(Integer blogId, CommentStatus status);
}