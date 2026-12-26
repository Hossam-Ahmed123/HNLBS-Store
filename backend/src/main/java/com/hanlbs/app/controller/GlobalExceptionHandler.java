package com.hanlbs.app.controller;

import java.util.Collections;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.hanlbs.app.exceptions.BlogNotFoundException;

@ControllerAdvice

public class GlobalExceptionHandler {
	@ExceptionHandler(value = BlogNotFoundException.class)
	public ResponseEntity blogNotFoundException(BlogNotFoundException blogNotFoundException) {
		return new ResponseEntity("Error", HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(value = AuthenticationException.class)
	public ResponseEntity<?> authenticationException(AuthenticationException exception) {
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(Collections.singletonMap("message", "Invalid username or password."));
	}
}
