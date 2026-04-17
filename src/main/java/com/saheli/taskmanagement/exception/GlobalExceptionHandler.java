package com.saheli.taskmanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleResourceNotFound(
            ResourceNotFoundException ex) {

     Map<String, String> errors = new HashMap<>();
    errors.put("status", ex.getMessage());
      return new ResponseEntity<>(
            errors,
            HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadRequestException.class)
public ResponseEntity<Map<String, String>> handleBadRequest(
        BadRequestException ex) {
  Map<String, String> errors = new HashMap<>();
  errors.put("status", ex.getMessage());
      return new ResponseEntity<>(
            errors,
            HttpStatus.BAD_REQUEST);
}


@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, String>> handleValidationErrors(
        MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();

    ex.getBindingResult().getFieldErrors()
            .forEach(error ->
                    errors.put(
                            error.getField(),
                            error.getDefaultMessage()
                    ));

    return new ResponseEntity<>(
            errors,
            HttpStatus.BAD_REQUEST);
}
}