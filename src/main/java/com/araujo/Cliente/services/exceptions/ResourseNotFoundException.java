package com.araujo.Cliente.services.exceptions;

public class ResourseNotFoundException extends  RuntimeException {
    public ResourseNotFoundException(String message) {
        super(message);
    }
}
