package com.cargoconnect.auth.common;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ApiException.class)
	public ResponseEntity<String> handleApiException(Exception ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
}
