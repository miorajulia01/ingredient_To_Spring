package org.example.ingredient_to_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DishEntity {
    private Integer id;
    private String name;
    private DishTypeEnumEntity dishType;
    private Double sellingPrice;
    private List<DishIngredientEntity> dishIngredients;

    public Double getDishCost() {
        double totalCost = 0.0;
        if (dishIngredients == null || dishIngredients.isEmpty()) {
            return totalCost;
        }

        for(DishIngredientEntity di : dishIngredients){
            IngredientEntity ingredient = di.getIngredient();
            if (ingredient != null && ingredient.getPrice() != null || di.getQuantityRequired() != null) {
                totalCost += ingredient.getPrice() * di.getQuantityRequired();
            }
        }
        return totalCost;
    }

    public Double getGrossMargin() {
        if (sellingPrice == null) {
            throw new IllegalStateException("Impossible de calculer la marge : " + "le prix de vente n'est pas encore fixé.");
        }
        return sellingPrice - getDishCost();
    }

    public void addIngredient(IngredientEntity ingredient, Double quantity, UnitTypeEntity unit) {
        if (ingredient == null) return;
        DishIngredientEntity di = new DishIngredientEntity();
        di.setIngredient(ingredient);
        di.setQuantityRequired(quantity);
        di.setUnit(unit);
        if (dishIngredients == null) {
            dishIngredients = new ArrayList<>();
        }
        dishIngredients.add(di);
    }
}
