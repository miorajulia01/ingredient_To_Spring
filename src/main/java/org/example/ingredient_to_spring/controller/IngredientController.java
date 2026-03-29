package org.example.ingredient_to_spring.controller;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.repository.IngredientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class IngredientController {
    private final IngredientRepository ingredientRepository;

    @GetMapping("ingredients")
    public List<IngredientEntity> getAllIngredient(){
        return ingredientRepository.findAllIngredient();
    }

    @GetMapping("ingredients/{id}")
    public ResponseEntity<?> getIngredientById(@PathVariable Integer id){
        try{
            IngredientEntity ing = ingredientRepository.findById(id);
            return ResponseEntity.ok(ing);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ingredient.id = " + id + " is not found");
        }
    }
}
