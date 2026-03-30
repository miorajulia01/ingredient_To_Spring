package org.example.ingredient_to_spring.service;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.exception.IngredientsException;   // ← Cet import est correct maintenant
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.model.StockValueEntity;
import org.example.ingredient_to_spring.repository.IngredientRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public List<IngredientEntity> getAll() {
        return ingredientRepository.findAllIngredient();
    }

    public IngredientEntity getById(Integer id) {
        IngredientEntity ingredient = ingredientRepository.findById(id);

        if (ingredient == null) {
            throw new IngredientsException("Ingredient.id=" + id + " is not found");
        }

        return ingredient;
    }

    public StockValueEntity getStockValueAt(Integer id, Instant at) {
        getById(id);   // Vérifie que l'ingrédient existe (lance l'exception si non trouvé)
        return ingredientRepository.getStockValueAt(id, at);
    }
}