
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.Food;
import com.rmn.eatwise_backend.repository.FoodRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class FoodService {

    private final FoodRepository foodRepo;

    public FoodService(FoodRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public List<Food> getAll() {
        return foodRepo.findAll();
    }

    public Optional<Food> getById(Integer id) {
        return foodRepo.findById(id);
    }

    public Food create(Food food) {
        return foodRepo.save(food);
    }

    public Food update(Integer id, Food updated) {
        return foodRepo.findById(id)
            .map(food -> {
                food.setCategoryId(updated.getCategoryId());
                food.setFoodName(updated.getFoodName());
                food.setDescription(updated.getDescription());
                food.setPrice(updated.getPrice());
                food.setImg(updated.getImg());
                return foodRepo.save(food);
            })
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Food not found"));
    }

    public void delete(Integer id) {
        if (!foodRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Food not found");
        }
        foodRepo.deleteById(id);
    }
}