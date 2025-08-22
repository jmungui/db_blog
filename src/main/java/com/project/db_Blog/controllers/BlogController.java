package com.project.db_Blog.controllers;

import com.project.db_Blog.model.Blog;
import com.project.db_Blog.services.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/blogs")
public class BlogController {

    private final BlogService service;

    public BlogController(BlogService service) {
        this.service = service;
    }

    // Mostrar lista de blogs
    @GetMapping
    public String listBlogs(Model model) {
        model.addAttribute("blogs", service.getAll());
        return "blogs/list"; // carpeta blogs/list.html
    }

    // Formulario para nuevo blog
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("blog", new Blog());
        return "blogs/form";
    }

    // Guardar nuevo blog
    @PostMapping
    public String saveBlog(@ModelAttribute Blog blog) {
        service.save(blog);
        return "redirect:/blogs";
    }

    // Formulario para editar blog
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        Blog blog = service.getById(id).orElseThrow(() -> new RuntimeException("Blog no encontrado"));
        model.addAttribute("blog", blog);
        return "blogs/form";
    }

    // Actualizar blog
    @PostMapping("/update/{id}")
    public String updateBlog(@PathVariable Integer id, @ModelAttribute Blog blog) {
        service.update(id, blog);
        return "redirect:/blogs";
    }

    // Eliminar blog
    @GetMapping("/delete/{id}")
    public String deleteBlog(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/blogs";
    }

}
