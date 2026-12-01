package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping
    public String college() {
        return "MTIEAT Engineering College";
    }

    @GetMapping("/department")
    public String department() {
        return "Data Science";
    }

    @GetMapping("/course")
    public String course() {
        return "B.Tech - Data Science";
    }
}