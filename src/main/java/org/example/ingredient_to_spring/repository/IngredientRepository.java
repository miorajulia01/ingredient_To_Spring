package org.example.ingredient_to_spring.repository;

import lombok.RequiredArgsConstructor;
import org.example.ingredient_to_spring.model.CategoryEntity;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class IngredientRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<IngredientEntity> findAllIngredient() {
        String sql = "select id, name, price, category from ingredient order by id";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(IngredientEntity.class));
    }

    public IngredientEntity findById(Integer id) {
        String sql = "select id, name, price, category from ingredient where id = ?";
        try {
            IngredientEntity ing = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(IngredientEntity.class), id);
            return ing;
        } catch (DataAccessException e) {
            throw new RuntimeException("Erreur lors de la recherche du plat id = " +  id  + ": " + e.getMessage());
        }

    }
}
