package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.DishEntity;
import org.example.ingredient_to_spring.model.DishIngredientEntity;
import org.example.ingredient_to_spring.repository.DishRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dishes")
@RequiredArgsConstructor
public class DishController {
    private final DishRepository dishRepository;

    @GetMapping("/dish")
    public List<DishEntity> getAll() {
        return dishRepository.findAll();
    }

    @PutMapping("/{id}/ingredients")
    public List<DishIngredientEntity> updateIngredients(@PathVariable Integer id, @RequestBody List<DishIngredientEntity> ingredients) {
        dishRepository.updateDishIngredients(id, ingredients);
        return dishRepository.findByID(id);
    }
}

