package com.project.db_Blog.services;

import com.project.db_Blog.model.Blog;

import java.util.List;
import java.util.Optional;

public interface BlogService{

    List<Blog> getAll();
    Optional<Blog> getById(Integer id);
    Blog save(Blog blog);
    Blog update(Integer id, Blog blog);
    void delete(Integer id);

}
