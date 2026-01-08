package com.ayush.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handelValidationError(MethodArgumentNotValidException ex){
		String msg=ex.getBindingResult().getFieldError().getDefaultMessage();
		ErrorResponse error=new ErrorResponse();
		error.setMessage(msg);
		error.setStatus(HttpStatus.BAD_REQUEST.value());
		error.setDateTime(LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStudentNotFoundExe(StudentNotFoundException ex){
		ErrorResponse er=new ErrorResponse();
		er.setStatus(HttpStatus.NOT_ACCEPTABLE.value());
		er.setDateTime(LocalDateTime.now());
		er.setMessage(ex.getMessage());
		return new ResponseEntity<>(er,HttpStatus.NOT_ACCEPTABLE);
	}
	
	
	@ExceptionHandler(StudentAlreadyExistException.class)
	public ResponseEntity<ErrorResponse> handleStudentExist(StudentAlreadyExistException ex){
		ErrorResponse er=new ErrorResponse();
		er.setStatus(404);
		er.setDateTime(LocalDateTime.now());
		er.setMessage(ex.getMessage());
		return new ResponseEntity<>(er,HttpStatus.BAD_REQUEST);
	}

}
