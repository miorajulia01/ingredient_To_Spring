package org.example.ingredient_to_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockValueEntity {
    private double quantity;
    private UnitTypeEntity unit;
}
