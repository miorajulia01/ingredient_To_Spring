package org.example.ingredient_to_spring.model;

import lombok.Data;

@Data
public class DishIngredientEntity {
    private Integer id;
    private DishEntity dish;
    private IngredientEntity ingredient;
    private Double quantityRequired;
    private UnitTypeEntity unit;
}
