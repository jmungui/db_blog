package com.project.db_Blog.services.impl;

import com.project.db_Blog.model.Blog;
import org.springframework.stereotype.Service;
import com.project.db_Blog.repository.BlogRepository;
import com.project.db_Blog.services.BlogService;

import java.util.List;
import java.util.Optional;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository repository;

    public BlogServiceImpl(BlogRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Blog> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Blog> getById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Blog save(Blog blog) {
        return repository.save(blog);
    }

    @Override
    public Blog update(Integer id, Blog newBlog) {
        return repository.findById(id)
                .map(b -> {
                    b.setTitle(newBlog.getTitle());
                    b.setDescription(newBlog.getDescription());
                    return repository.save(b);
                }).orElseThrow(() -> new RuntimeException("Blog not found"));
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

}
