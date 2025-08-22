package com.project.db_Blog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "blogs_readers")
public class BlogReader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "r_id", nullable = false) // coincide con tu tabla
    private Reader reader;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "b_id", nullable = false) // coincide con tu tabla
    private Blog blog;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public Blog getBlog() {
        return blog;
    }

    public void setBlog(Blog blog) {
        this.blog = blog;
    }
}
