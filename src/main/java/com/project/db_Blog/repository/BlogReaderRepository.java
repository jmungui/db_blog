package com.project.db_Blog.repository;

import com.project.db_Blog.model.BlogReader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BlogReaderRepository extends JpaRepository<BlogReader, Integer> {
    // consultas por FK (nota el _ para navegar propiedad anidada)
    List<BlogReader> findByReader_Id(Integer readerId);
    List<BlogReader> findByBlog_Id(Integer blogId);
}
