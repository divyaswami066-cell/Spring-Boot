package com.example.demo.Controller;



import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryController {

    @GetMapping("/books")
    public String getAllBooks() {
        return "All books displayed";
    }

    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    @GetMapping("/books/search")
    public String searchBookByAuthor(
            @RequestParam String author) {
        return "Books by author: " + author;
    }

    @PostMapping("/books")
    public String addBook(@RequestBody String book) {
        return "Book added successfully: " + book;
    }

    @PutMapping("/books/{id}")
    public String updateBook(
            @PathVariable int id,
            @RequestBody String book) {
        return "Book ID: " + id
                + " updated successfully: " + book;
    }

    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book ID: " + id + " deleted successfully";
    }
}
