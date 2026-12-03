package com.formation.livresapi.exception;

public class LivreNotFoundException extends RuntimeException {

    public LivreNotFoundException(String message) {
        super(message);
    }
}
