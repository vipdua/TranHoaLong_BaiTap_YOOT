package com.example.blog_api.service.impl;

import com.example.blog_api.entity.Tag;
import com.example.blog_api.repository.TagRepository;
import com.example.blog_api.service.TagService;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    public TagServiceImpl(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    @Override
    public Set<Tag> findAllByIds(Set<Integer> ids) {
        return new HashSet<>(tagRepository.findAllById(ids));
    }
}