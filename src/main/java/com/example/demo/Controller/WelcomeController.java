package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Development";
    }

    @GetMapping("/about")
    public String about() {
        return "My name is Divya. I am a B.Tech Data Science student learning Java and Spring Boot.";
    }
}