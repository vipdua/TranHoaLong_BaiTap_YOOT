package com.example.blog_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true, nullable = false, columnDefinition = "varchar(50)")
    private String name;
    @Column(unique = true, columnDefinition = "varchar(50)")
    private String slug;

    // Set tường minh hơn List
    @ManyToMany(mappedBy = "tags")
    @JsonIgnore
    private Set<Blog> blog;
}