package org.example.ingredient_to_spring.repository;

import org.example.ingredient_to_spring.model.CategoryEntity;
import org.example.ingredient_to_spring.model.IngredientEntity;
import org.example.ingredient_to_spring.model.StockValueEntity;
import org.example.ingredient_to_spring.model.UnitTypeEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Repository
public class IngredientRepository {

    private final JdbcTemplate jdbcTemplate;

    public IngredientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // GET /ingredients
    public List<IngredientEntity> findAllIngredient() {
        String sql = "SELECT id, name, price, category FROM ingredient ORDER BY id";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            IngredientEntity ing = new IngredientEntity();
            ing.setId(rs.getInt("id"));
            ing.setName(rs.getString("name"));
            ing.setPrice(rs.getDouble("price"));
            ing.setCategory(CategoryEntity.valueOf(rs.getString("category")));
            return ing;
        });
    }

    // GET /ingredients/{id}
    public IngredientEntity findById(Integer id) {
        String sql = "SELECT id, name, price, category FROM ingredient WHERE id = ?";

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
            return null;   // On retourne null pour gérer le 404 dans le Controller
        }
    }

    // GET /ingredients/{id}/stock?at=...&unit=...
    public Double getRemainingStock(Integer ingredientId, Instant at, UnitTypeEntity unit) {
        String sql = """
            SELECT SUM(CASE WHEN type = 'OUT' THEN -quantity ELSE quantity END) as total
            FROM stock_movement 
            WHERE id_ingredient = ? 
              AND creation_datetime <= ?
            """;

        try {
            Double total = jdbcTemplate.queryForObject(sql, Double.class, ingredientId, Timestamp.from(at));
            return (total != null) ? total : 0.0;
        } catch (Exception e) {
            return 0.0;
        }
    }

    // Méthode métier (peut être utilisée ailleurs)
    public StockValueEntity getStockValueAt(Integer ingredientId, Instant at) {
        String sql = """
            SELECT SUM(CASE WHEN type = 'OUT' THEN -quantity ELSE quantity END) as total,
                   unit
            FROM stock_movement 
            WHERE id_ingredient = ? AND creation_datetime <= ?
            GROUP BY unit
            """;

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                    new StockValueEntity(
                            rs.getDouble("total"),
                            UnitTypeEntity.valueOf(rs.getString("unit"))
                    ), ingredientId, Timestamp.from(at));
        } catch (Exception e) {
            return new StockValueEntity(0.0, UnitTypeEntity.KG);
        }
    }
}