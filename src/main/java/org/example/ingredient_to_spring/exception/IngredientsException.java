package org.example.ingredient_to_spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Cette annotation dit à Spring : "Si cette erreur arrive, renvoie une 404"
@ResponseStatus(HttpStatus.NOT_FOUND)
public class IngredientsException extends RuntimeException {

    public IngredientsException(String message) {
        super(message);
    }
}