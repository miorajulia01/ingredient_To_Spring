package org.example.ingredient_to_spring.repository;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.CategoryEntity;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.model.StockValueEntity;
import org.example.ingredient_to_spring.model.UnitTypeEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class IngredientRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<IngredientEntity> findAllIngredient() {
        String sql = "select id, name, price, category from ingredient order by id";
        // Utilisation d'un RowMapper manuel pour gérer l'Enum Category
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            IngredientEntity ing = new IngredientEntity();
            ing.setId(rs.getInt("id"));
            ing.setName(rs.getString("name"));
            ing.setPrice(rs.getDouble("price"));
            ing.setCategory(CategoryEntity.valueOf(rs.getString("category")));
            return ing;
        });
    }

    public IngredientEntity findById(Integer id) {
        String sql = "select id, name, price, category from ingredient where id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                IngredientEntity ing = new IngredientEntity();
                ing.setId(rs.getInt("id"));
                ing.setName(rs.getString("name"));
                ing.setPrice(rs.getDouble("price"));
                ing.setCategory(CategoryEntity.valueOf(rs.getString("category")));
                return ing;
            }, id);
        } catch (DataAccessException e) {
            throw new RuntimeException("Ingredient.id=" + id + " is not found");        }
    }

    // 2.c : Calcul du stock à un instant T
    public StockValueEntity getStockValueAt(Integer ingredientId, Instant at) {
        String sql = """
            SELECT SUM(CASE WHEN type = 'OUT' THEN -quantity ELSE quantity END) as total, unit
            FROM stock_movement
            WHERE id_ingredient = ? AND creation_datetime <= ?
            GROUP BY unit
        """;
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                return new StockValueEntity(
                        rs.getDouble("total"),
                        UnitTypeEntity.valueOf(rs.getString("unit"))
                );
            }, ingredientId, Timestamp.from(at));
        } catch (Exception e) {
            return new StockValueEntity(0.0, UnitTypeEntity.KG);
        }
    }
}
