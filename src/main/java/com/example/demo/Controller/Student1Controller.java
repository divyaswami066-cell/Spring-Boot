package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class Student1Controller {

    @GetMapping("/student")
    public String student() {
        return "Student ID: 101, Name: Divya, Department: Data Science";
    }

    @GetMapping("/student/name")
    public String name() {
        return "Divya";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Data Science";
    }
}