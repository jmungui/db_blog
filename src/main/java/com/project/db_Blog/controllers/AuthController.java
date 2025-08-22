package com.project.db_Blog.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "login"; // thymeleaf template login.html
    }

    @GetMapping("/home")
    public String home() {
        return "home"; // después de login
    }

}
