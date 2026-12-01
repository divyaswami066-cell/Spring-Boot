package com.example.demo.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class FoodController {

    @GetMapping("/foods")
    public String getAllFoods() {
        return "All food items displayed";
    }

    @GetMapping("/foods/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    @GetMapping("/foods/category")
    public String getFoodsByCategory(
            @RequestParam String category) {
        return "Food items in category: " + category;
    }

    @PostMapping("/foods")
    public String addFood(@RequestBody String food) {
        return "Food item added successfully: " + food;
    }

    @PutMapping("/foods/{id}")
    public String updateFood(
            @PathVariable int id,
            @RequestBody String food) {
        return "Food ID: " + id
                + " updated successfully: " + food;
    }

    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food ID: " + id + " deleted successfully";
    }
}
