package com.project.db_Blog.services;

import com.project.db_Blog.model.Reader;
import java.util.List;
import java.util.Optional;

public interface ReaderService {
    List<Reader> getAll();
    Optional<Reader> getById(Integer id);
    Reader save(Reader reader);
    Reader update(Integer id, Reader reader);
    void delete(Integer id);


}
