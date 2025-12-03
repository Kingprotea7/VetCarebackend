package com.example.proyecto.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.proyecto.servicios.RegistroInvalidoException;

public class GlobalExceptionHandler {
 @ExceptionHandler(RegistroInvalidoException.class)
    public ResponseEntity<?> manejarRegistroInvalido(RegistroInvalidoException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT) // Código 409
                .body("{\"mensaje\": \"" + ex.getMessage() + "\"}");
    }
}
