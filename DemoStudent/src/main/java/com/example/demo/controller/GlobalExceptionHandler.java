package com.example.demo.controller;

import org.springframework.context.annotation.aspectj.EnableSpringConfigured;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exception.InvalidRollNoException;

@ControllerAdvice
@RestControllerAdvice
@EnableSpringConfigured
public class GlobalExceptionHandler {
	
	@ExceptionHandler({InvalidRollNoException.class})
	public ResponseEntity<?> invalidRollNo(InvalidRollNoException e){
		return ResponseEntity.status(700).body(e.getMessage());
	} 
	
}
