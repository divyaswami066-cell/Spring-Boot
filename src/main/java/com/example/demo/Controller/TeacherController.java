package com.example.demo.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/teacher")

public class TeacherController {
    @DeleteMapping("/name")
    public String calling(){
        return "Divya";
    }
    @DeleteMapping("/leapyear")
    public int leapyear(){
        return 2028;
    }
}