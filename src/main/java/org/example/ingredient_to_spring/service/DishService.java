package org.example.ingredient_to_spring.service;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.exception.DishException;
import org.example.ingredient_to_spring.model.DishEntity;
import org.example.ingredient_to_spring.model.DishIngredientEntity;
import org.example.ingredient_to_spring.repository.DishRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DishService {
    private final DishRepository dishRepository;

    public List<DishEntity> getAll() {
        return dishRepository.findAll();
    }

    public DishEntity getById(Integer id) {
        DishEntity dish = dishRepository.findById(id);
        if (dish == null) {
            throw new DishException("Dish.id=" + id + " is not found");
        }
        return dish;
    }

    @Transactional
    public DishEntity updateIngredients(Integer id, List<DishIngredientEntity> ingredients) {
        getById(id); // Vérifie que le plat existe
        dishRepository.updateDishIngredients(id, ingredients);
        return dishRepository.findById(id); // Retourne le plat mis à jour
    }
}