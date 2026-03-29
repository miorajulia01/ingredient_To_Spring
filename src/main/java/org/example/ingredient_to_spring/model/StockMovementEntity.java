package org.example.ingredient_to_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class StockMovementEntity {
    private Integer id;
    private StockValueEntity value;
    private MovementTypeEntity type;
    private Instant creationDatetime;
}
