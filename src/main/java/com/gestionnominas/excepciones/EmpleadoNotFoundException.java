package com.gestionnominas.excepciones;

public class EmpleadoNotFoundException extends RuntimeException {

    public EmpleadoNotFoundException(String message) {
        super(message);
    }
}
