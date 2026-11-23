package com.araujo.Cliente.controllers.handleres;

import com.araujo.Cliente.Dto.entregaError.CustomError;
import com.araujo.Cliente.Dto.entregaError.ViolationData;
import com.araujo.Cliente.services.exceptions.DatabaseException;
import com.araujo.Cliente.services.exceptions.ResourceAlreadyExist;
import com.araujo.Cliente.services.exceptions.ResourseNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ControllerException {

    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<CustomError> resourseNotFound(ResourseNotFoundException exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomError customError = new CustomError(Instant.now(),status.value(),exception.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(customError);
    }

    @ExceptionHandler(ResourceAlreadyExist.class)
    public ResponseEntity<CustomError> resourseAlreadyExist(ResourceAlreadyExist exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        CustomError customError = new CustomError(Instant.now(),status.value(),exception.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(customError);
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<CustomError> databaseException(DatabaseException exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        CustomError customError = new CustomError(Instant.now(),status.value(),exception.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(customError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ViolationData> methodArgumentNotValidException(MethodArgumentNotValidException exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
        ViolationData errors = new ViolationData(Instant.now(),status.value(),"Dados invalidos",request.getRequestURI());
        for(FieldError error : exception.getBindingResult().getFieldErrors()) {
            errors.addFildError(error.getField(), error.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(errors);
    }
}
