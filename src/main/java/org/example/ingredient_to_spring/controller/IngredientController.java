package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.model.StockValueEntity;
import org.example.ingredient_to_spring.repository.IngredientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant; // <--- C'est cet import qui règle le problème
import java.util.List;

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
                    .body("Ingredient.id = " + id + " is not found");
        }
        return ResponseEntity.ok(ing);
    }

    // Correction de l'URL : {id} au lieu de {id]
    @GetMapping("/ingredients/{id}/stock")
    public ResponseEntity<?> getStock(
            @PathVariable Integer id,
            @RequestParam(required = false) Instant at, // Changé String en Instant ici
            @RequestParam(required = false) String unit) {

        // 1. Validation des paramètres (Point 2.c du sujet)
        if (at == null || unit == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Either mandatory query parameter `at` or `unit` is not provided.");
        }

        // 2. Vérification de l'existence (Point 2.b du sujet)
        if (ingredientRepository.findById(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ingredient.id=" + id + " is not found");
        }

        // 3. Appel du repository (Le "at" n'est plus en rouge car c'est un Instant)
        StockValueEntity stock = ingredientRepository.getStockValueAt(id, at);
        return ResponseEntity.ok(stock);
    }
}