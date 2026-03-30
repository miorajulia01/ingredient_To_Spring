package org.example.ingredient_to_spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DishException extends RuntimeException {

    public DishException(String message) {
        // C'est super(message) qui permet à Spring de récupérer le texte pour Postman
        super(message);
    }
}