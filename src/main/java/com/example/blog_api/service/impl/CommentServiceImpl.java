package com.example.blog_api.service.impl;

import com.example.blog_api.entity.Comment;
import com.example.blog_api.entity.CommentStatus;
import com.example.blog_api.repository.CommentRepository;
import com.example.blog_api.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    public CommentServiceImpl(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Override
    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public Optional<Comment> findById(Integer id) {
        return commentRepository.findById(id);
    }

    @Override
    public List<Comment> getVisibleComments(Integer blogId) {
        return commentRepository.findByBlog_IdAndStatus(blogId, CommentStatus.VISIBLE);
    }
}