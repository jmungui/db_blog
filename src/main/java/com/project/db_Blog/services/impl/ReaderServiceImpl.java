package com.project.db_Blog.services.impl;

import com.project.db_Blog.model.Reader;
import org.springframework.stereotype.Service;
import com.project.db_Blog.repository.ReaderRepository;
import com.project.db_Blog.services.ReaderService;

import java.util.List;
import java.util.Optional;

@Service
public class ReaderServiceImpl implements ReaderService {
    private final ReaderRepository repository;

    public ReaderServiceImpl(ReaderRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Reader> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Reader> getById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Reader save(Reader reader) {
        return repository.save(reader);
    }

    @Override
    public Reader update(Integer id, Reader newReader) {
        return repository.findById(id)
                .map(r -> {
                    r.setName(newReader.getName());
                    return repository.save(r);
                }).orElseThrow(() -> new RuntimeException("Reader not found"));
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
