package com.example.bff.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;

@RestControllerAdvice
public class ApiExceptionHandler {

    // BFF devuelve respuesta desde bdget
    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<String> errorDeBdget(RestClientResponseException e) {
        return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
    }

    // bdget no responde (apagado o inalcanzable)
    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<Map<String, String>> bdgetNoDisponible(ResourceAccessException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(Map.of("error", "El servicio bdget no está disponible"));
    }
}