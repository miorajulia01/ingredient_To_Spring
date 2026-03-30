package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.DishEntity;
import org.example.ingredient_to_spring.model.DishIngredientEntity;
import org.example.ingredient_to_spring.service.DishService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;

    @GetMapping
    public List<DishEntity> getAll() {
        return dishService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(dishService.getById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Dish.id=" + id + " is not found");
        }
    }

    @PutMapping("/{id}/ingredients")
    public ResponseEntity<?> updateIngredients(
            @PathVariable Integer id,
            @RequestBody List<DishIngredientEntity> ingredients) {

        try {
            return ResponseEntity.ok(dishService.updateIngredients(id, ingredients));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Dish.id=" + id + " is not found");
        }
    }
}