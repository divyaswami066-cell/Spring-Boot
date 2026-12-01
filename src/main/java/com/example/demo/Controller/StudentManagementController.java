package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudentManagementController {

    @GetMapping("/students")
    public String getAllStudents() {
        return "All students displayed";
    }

    @GetMapping("/students/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody String student) {
        return "Student added successfully: " + student;
    }

    @PutMapping("/students/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody String student) {
        return "Student ID: " + id + " updated successfully: " + student;
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student ID: " + id + " deleted successfully";
    }
}

