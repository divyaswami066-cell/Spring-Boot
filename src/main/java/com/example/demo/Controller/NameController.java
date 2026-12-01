package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class NameController {

    @PostMapping("/name")
    public String updateName() {
        return "Hello, My name is Divya Swami";
    }

    @PostMapping("/leapyear")
    public int updateLeapyear() {
        return 2028;
    }
}