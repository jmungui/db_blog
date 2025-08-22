package com.project.db_Blog.services.impl;

import com.project.db_Blog.model.BlogReader;
import com.project.db_Blog.repository.BlogReaderRepository;
import com.project.db_Blog.services.BlogReaderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogReaderServiceImpl implements BlogReaderService {

    private final BlogReaderRepository repository;

    public BlogReaderServiceImpl(BlogReaderRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<BlogReader> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<BlogReader> getById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public BlogReader save(BlogReader blogReader) {
        return repository.save(blogReader);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

}
