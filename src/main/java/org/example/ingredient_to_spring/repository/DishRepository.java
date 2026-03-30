package org.example.ingredient_to_spring.repository;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.*;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DishRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<DishEntity> findAll() {
        String sql = "SELECT id, name, price, dish_type FROM dish ORDER BY id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            DishEntity dish = new DishEntity();
            dish.setId(rs.getInt("id"));
            dish.setName(rs.getString("name"));
            dish.setSellingPrice(rs.getDouble("price"));
            dish.setDishType(DishTypeEnumEntity.valueOf(rs.getString("dish_type")));
            return dish;
        });
    }

    public DishEntity findById(Integer id) {
        String sqlDish = "SELECT * FROM dish WHERE id = ?";

        try {
            // Étape 1 : Récupérer le plat
            DishEntity dish = jdbcTemplate.queryForObject(sqlDish, (rs, rowNum) -> {
                DishEntity d = new DishEntity();
                d.setId(rs.getInt("id"));
                d.setName(rs.getString("name"));
                d.setSellingPrice(rs.getDouble("price"));
                d.setDishType(DishTypeEnumEntity.valueOf(rs.getString("dish_type")));
                return d;
            }, id);

            // Étape 2 : Récupérer les ingrédients associés
            String sqlIngredients = """
                SELECT di.quantity_required, di.unit, i.id, i.name, i.price, i.category 
                FROM dish_ingredient di
                JOIN ingredient i ON di.id_ingredient = i.id
                WHERE di.id_dish = ?
            """;

            List<DishIngredientEntity> ingredients = jdbcTemplate.query(sqlIngredients, (rs, rowNum) -> {
                DishIngredientEntity di = new DishIngredientEntity();
                di.setQuantityRequired(rs.getDouble("quantity_required"));
                di.setUnit(UnitTypeEntity.valueOf(rs.getString("unit")));

                IngredientEntity ing = new IngredientEntity();
                ing.setId(rs.getInt("id"));
                ing.setName(rs.getString("name"));
                ing.setPrice(rs.getDouble("price"));
                ing.setCategory(CategoryEntity.valueOf(rs.getString("category")));

                di.setIngredient(ing);
                return di;
            }, id);

            dish.setDishIngredients(ingredients);
            return dish;

        } catch (EmptyResultDataAccessException e) {
            // Si l'ID n'existe pas, on renvoie null proprement
            return null;
        }
    }

    @Transactional
    public void updateDishIngredients(Integer dishId, List<DishIngredientEntity> ingredients) {
        jdbcTemplate.update("DELETE FROM dish_ingredient WHERE id_dish = ?", dishId);
        if (ingredients != null) {
            String sql = "INSERT INTO dish_ingredient (id_dish, id_ingredient, quantity_required, unit) VALUES (?, ?, ?, ?::unit_type)";
            for (DishIngredientEntity di : ingredients) {
                jdbcTemplate.update(sql,
                        dishId,
                        di.getIngredient().getId(),
                        di.getQuantityRequired(),
                        di.getUnit().name()
                );
            }
        }
    }
}