package org.example.ingredient_to_spring.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Repository
public class DishRepository {
    private final JdbcTemplate jdbcTemplate;


}
