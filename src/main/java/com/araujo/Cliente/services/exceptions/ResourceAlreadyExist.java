package com.araujo.Cliente.services.exceptions;

public class ResourceAlreadyExist extends RuntimeException{
    public ResourceAlreadyExist(String message) {
        super(message);
    }
}
