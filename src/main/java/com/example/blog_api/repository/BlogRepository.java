package com.example.blog_api.repository;

import com.example.blog_api.entity.Blog;
import com.example.blog_api.entity.BlogStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BlogRepository extends JpaRepository<Blog, Integer> {

    @Query("SELECT o FROM Blog o WHERE o.title = :title")
    List<Blog> findByTitle(@Param("title") String title);

    @Query("SELECT o FROM Blog o WHERE o.title LIKE %:title%")
    List<Blog> findByTitleLike(@Param("title") String title);

    List<Blog> findByTitleAndStatus(String title, BlogStatus status);

    @Query("SELECT o FROM Blog o WHERE o.title LIKE :title AND o.category.name LIKE :name")
    List<Blog> findByTitleAndCategory_Name(@Param("title") String title, @Param("name") String name);

    List<Blog> findByStatus(BlogStatus status);

    Optional<Blog> findBySlug(String slug);

    List<Blog> findByAuthor_Id(Integer userId);
}