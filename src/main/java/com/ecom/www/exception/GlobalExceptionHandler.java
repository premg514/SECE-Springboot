package com.ecom.www.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//Catches exceptions thrown from any controller and sends a proper status code + message
@RestControllerAdvice
public class GlobalExceptionHandler {

	//404 - product not found
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ProductNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	//409 - product id already used
	@ExceptionHandler(ProductAlreadyExistsException.class)
	public ResponseEntity<String> handleAlreadyExists(ProductAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
}
