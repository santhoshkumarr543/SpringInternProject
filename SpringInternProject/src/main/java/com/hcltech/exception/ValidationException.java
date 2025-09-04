package com.hcltech.exception;

import java.util.List;

import org.springframework.validation.FieldError;

public class ValidationException extends RuntimeException{

	List<FieldError>errors;
	

	public ValidationException(List<FieldError> errors) {
		super();
		this.errors = errors;
	}

	public List<FieldError> getErrors() {
		return errors;
	}

	public void setErrors(List<FieldError> errors) {
		this.errors = errors;
	}
	
}
