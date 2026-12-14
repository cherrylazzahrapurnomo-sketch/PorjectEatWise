package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.Food;
import com.rmn.eatwise_backend.service.FoodService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    private final FoodService service;

    public FoodController(FoodService service) {
        this.service = service;
    }

    @GetMapping
    public List<Food> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Food getById(@PathVariable Integer id) {
        return service.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Food not found"));
    }

    @PostMapping
    public Food create(@RequestBody Food food) {
        return service.create(food);
    }

    @PutMapping("/{id}")
    public Food update(@PathVariable Integer id, @RequestBody Food food) {
        return service.update(id, food);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Deleted: " + id;
    }
}