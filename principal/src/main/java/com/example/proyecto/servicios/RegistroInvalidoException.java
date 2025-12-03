package com.example.proyecto.servicios;

public class RegistroInvalidoException extends RuntimeException{
    public RegistroInvalidoException(String mensaje) {
        super(mensaje);
    }
}
