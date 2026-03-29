package org.example.ingredient_to_spring.model;


import lombok.Data;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.example.ingredient_to_spring.model.StockMovementEntity;

@Data
public class IngredientEntity {
    private Integer id;
    private String name;
    private CategoryEntity category;
    private Double price;
    private List<StockMovementEntity> stockMovementList = new ArrayList<>();

    public StockValueEntity getStockValueAt(Instant t) {
        double total = 0.0;
        for (StockMovementEntity m : stockMovementList) {
            if (m.getCreationDatetime() != null && !m.getCreationDatetime().isAfter(t)) {
                if (m.getType() == MovementTypeEntity.IN) {
                    total += m.getValue().getQuantity();
                } else if (m.getType() == MovementTypeEntity.OUT) {
                    total -= m.getValue().getQuantity();
                }
            }
        }
        return new StockValueEntity(total, UnitTypeEntity.KG);
    }
}

