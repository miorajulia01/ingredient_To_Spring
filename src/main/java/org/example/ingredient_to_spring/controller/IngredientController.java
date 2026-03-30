package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.model.StockValueEntity;
import org.example.ingredient_to_spring.model.UnitTypeEntity;
import org.example.ingredient_to_spring.repository.IngredientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class IngredientController {

    private final IngredientRepository ingredientRepository;

    @GetMapping("/ingredients")
    public List<IngredientEntity> getAllIngredient() {
        return ingredientRepository.findAllIngredient();
    }

    @GetMapping("/ingredients/{id}")
    public ResponseEntity<?> getIngredientById(@PathVariable Integer id) {
        IngredientEntity ing = ingredientRepository.findById(id);

        if (ing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ingredient.id=" + id + " is not found");
        }
        return ResponseEntity.ok(ing);
    }

    @GetMapping("/ingredients/{id}/stock")
    public ResponseEntity<?> getStock(
            @PathVariable Integer id,
            @RequestParam(required = false) Instant at,      // obligatoire
            @RequestParam(required = false) UnitTypeEntity unit) {   // obligatoire

        // Vérification des paramètres (400)
        if (at == null || unit == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Either mandatory query parameter `at` or `unit` is not provided.");
        }

        // Vérification si l'ingrédient existe
        IngredientEntity ingredient = ingredientRepository.findById(id);
        if (ingredient == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ingredient.id=" + id + " is not found");
        }

        // Calcul du stock restant
        Double quantity = ingredientRepository.getRemainingStock(id, at, unit);

        return ResponseEntity.ok(Map.of(
                "quantity", quantity,
                "unit", unit
        ));
    }
}