package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.DishEntity;
import org.example.ingredient_to_spring.model.DishIngredientEntity;
import org.example.ingredient_to_spring.repository.DishRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DishController {
    private final DishRepository dishRepository;

    // GET /dishes -> Liste de tous les plats
    @GetMapping("/dishes")
    public List<DishEntity> getAll() {
        return dishRepository.findAll();
    }

    // GET /dishes/{id} -> Voir un plat précis avec ses ingrédients
    @GetMapping("/dishes/{id}")
    public ResponseEntity<?> getOne(@PathVariable Integer id) {
        try {
            DishEntity dish = dishRepository.findById(id);
            return ResponseEntity.ok(dish);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            // Gestion de l'erreur 404 demandée
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Dish.id=" + id + " is not found");
        }
    }

    // PUT /dishes/{id}/ingredients -> Modifier la recette
    @PutMapping("/dishes/{id}/ingredients")
    public ResponseEntity<?> updateIngredients(@PathVariable Integer id, @RequestBody List<DishIngredientEntity> ingredients) {
        try {
            // On vérifie d'abord si le plat existe avant de modifier quoi que ce soit
            dishRepository.findById(id);

            dishRepository.updateDishIngredients(id, ingredients);

            // On renvoie le plat complet mis à jour
            return ResponseEntity.ok(dishRepository.findById(id));

        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            // Gestion de l'erreur 404 demandée
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Dish.id=" + id + " is not found");
        }
    }
}