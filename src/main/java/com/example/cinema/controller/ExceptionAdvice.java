package com.example.cinema.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class ExceptionAdvice {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex){
		return ResponseEntity.badRequest().body("Erreur de validation");
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleAll(Exception ex){
		return ResponseEntity.status(500).body("Erreur: " + ex.getMessage());
	}
}
