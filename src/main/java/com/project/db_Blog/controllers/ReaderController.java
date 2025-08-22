package com.project.db_Blog.controllers;

import com.project.db_Blog.model.Reader;
import com.project.db_Blog.services.ReaderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/readers")
public class ReaderController {

    private final ReaderService readerService;

    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }

    @GetMapping
    public String listReaders(Model model) {
        model.addAttribute("readers", readerService.getAll());
        return "readers/list"; // Thymeleaf template
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("reader", new Reader());
        return "readers/form";
    }

    @PostMapping
    public String createReader(@Valid @ModelAttribute Reader reader, BindingResult result) {
        if (result.hasErrors()) {
            return "readers/form";
        }
        readerService.save(reader);
        return "redirect:/readers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Reader reader = readerService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Reader Id:" + id));
        model.addAttribute("reader", reader);
        return "readers/form";
    }

    @PostMapping("/update/{id}")
    public String updateReader(@PathVariable Integer id, @Valid @ModelAttribute Reader reader, BindingResult result) {
        if (result.hasErrors()) {
            return "readers/form";
        }
        reader.setId(id);
        readerService.save(reader);
        return "redirect:/readers";
    }

    @GetMapping("/delete/{id}")
    public String deleteReader(@PathVariable Integer id) {
        readerService.delete(id);
        return "redirect:/readers";
    }
}