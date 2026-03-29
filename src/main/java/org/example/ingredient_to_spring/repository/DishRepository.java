//package org.example.ingredient_to_spring.repository;
//
//import lombok.RequiredArgsConstructor;
//import org.example.ingredient_to_spring.model.DishEntity;
//import org.example.ingredient_to_spring.model.DishTypeEnumEntity;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Repository;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RequiredArgsConstructor
//@Repository
//public class DishRepository {
//    private final JdbcTemplate jdbcTemplate;
//
//    public List<DishEntity> findAll() {
//        String sql = "select id, name, dish_type, price from dish order by id";
//        List<DishEntity> dishes = jdbcTemplate.query(sql, (rs, rowNum) -> {
//            DishEntity dish = new DishEntity();
//            dish.setId(rs.getInt("id"));
//            dish.setName(rs.getString("name"));
//            dish.setDishType(DishTypeEnumEntity.valueOf(rs.getString("dish_type")));
//            dish.setSellingPrice(rs.getObject("price") == null ? null : rs.getDouble("price"));
//            return dish;
//        });
//        for (DishEntity dish : dishes) {
//            dish.setDishIngredients(findDishIngredients(dish.getId()));
//        }
//        return dishes;
//    }
//
//    public void updateIngredients(Integer dishId, List<DishIngredientEntity> ingredients) {
//        // Point 1.e du sujet : Associer/Dissocier (On nettoie et on réinsère)
//        jdbc.update("DELETE FROM dish_ingredient WHERE id_dish = ?", dishId);
//
//        String sql = "INSERT INTO dish_ingredient (id_dish, id_ingredient, quantity_required, unit) VALUES (?, ?, ?, ?::unit_type)";
//        for (DishIngredientEntity di : ingredients) {
//            jdbc.update(sql, dishId, di.getIngredient().getId(), di.getQuantityRequired(), di.getUnit().name());
//        }
//    }
//
//    private List<DishIngredientEntity> findIngredientsByDishId(Integer dishId) {
//        String sql = "SELECT di.quantity_required, di.unit, i.id, i.name, i.price, i.category " +
//                "FROM dish_ingredient di JOIN ingredient i ON di.id_ingredient = i.id WHERE di.id_dish = ?";
//        return jdbc.query(sql, (rs, rowNum) -> {
//            DishIngredientEntity di = new DishIngredientEntity();
//            di.setQuantityRequired(rs.getDouble("quantity_required"));
//            di.setUnit(UnitTypeEntity.valueOf(rs.getString("unit")));
//
//            IngredientEntity ing = new IngredientEntity();
//            ing.setId(rs.getInt("id"));
//            ing.setName(rs.getString("name"));
//            ing.setPrice(rs.getDouble("price"));
//            ing.setCategory(CategoryEntity.valueOf(rs.getString("category")));
//
//            di.setIngredient(ing);
//            return di;
//        }, dishId);
//
//}
