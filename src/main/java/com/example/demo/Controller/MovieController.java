package com.example.demo.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class MovieController {

    @GetMapping("/movies")
    public String getAllMovies() {
        return "All movies displayed";
    }

    @GetMapping("/movies/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    @GetMapping("/movies/genre")
    public String getMoviesByGenre(
            @RequestParam String genre) {
        return "Movies in genre: " + genre;
    }

    @PostMapping("/movies")
    public String addMovie(@RequestBody String movie) {
        return "Movie added successfully: " + movie;
    }

    @PutMapping("/movies/{id}")
    public String updateMovie(
            @PathVariable int id,
            @RequestBody String movie) {
        return "Movie ID: " + id
                + " updated successfully: " + movie;
    }

    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie ID: " + id + " deleted successfully";
    }
}
