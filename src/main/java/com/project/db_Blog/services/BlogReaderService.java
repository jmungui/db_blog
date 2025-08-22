package com.project.db_Blog.services;

import com.project.db_Blog.model.BlogReader;

import java.util.List;
import java.util.Optional;

public interface BlogReaderService {

    List<BlogReader> getAll();
    Optional<BlogReader> getById(Integer id);
    BlogReader save(BlogReader blogReader);
    void delete(Integer id);

}
