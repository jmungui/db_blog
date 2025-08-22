package com.project.db_Blog.controllers;

import com.project.db_Blog.model.BlogReader;
import com.project.db_Blog.services.BlogReaderService;
import com.project.db_Blog.services.BlogService;
import com.project.db_Blog.services.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/blogs-readers")
public class BlogReaderController {

    private final BlogReaderService service;
    private final BlogService blogService;
    private final ReaderService readerService;

    public BlogReaderController(BlogReaderService service,
                                BlogService blogService,
                                ReaderService readerService) {
        this.service = service;
        this.blogService = blogService;
        this.readerService = readerService;
    }

    // Lista de blogs_readers
    @GetMapping
    public String listBlogReaders(Model model) {
        model.addAttribute("blogReaders", service.getAll());
        return "blogs_readers/list"; // carpeta blogs_readers/list.html
    }

    // Formulario para crear un nuevo BlogReader
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("blogReader", new BlogReader());
        model.addAttribute("blogs", blogService.getAll());
        model.addAttribute("readers", readerService.getAll());
        return "blogs_readers/form";
    }

    // Guardar o actualizar BlogReader
    @PostMapping
    public String saveBlogReader(@ModelAttribute BlogReader blogReader) {

        // Convertir los IDs a entidades completas
        blogReader.setBlog(blogService.getById(blogReader.getBlog().getId())
                .orElseThrow(() -> new RuntimeException("Blog no encontrado")));
        blogReader.setReader(readerService.getById(blogReader.getReader().getId())
                .orElseThrow(() -> new RuntimeException("Reader no encontrado")));

        service.save(blogReader);
        return "redirect:/blogs-readers";
    }

    // Formulario para editar BlogReader
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        BlogReader blogReader = service.getById(id)
                .orElseThrow(() -> new RuntimeException("BlogReader no encontrado"));
        model.addAttribute("blogReader", blogReader);
        model.addAttribute("blogs", blogService.getAll());
        model.addAttribute("readers", readerService.getAll());
        return "blogs_readers/form";
    }

    // Eliminar BlogReader
    @GetMapping("/delete/{id}")
    public String deleteBlogReader(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/blogs-readers";
    }
}
