package com.hcltech.dto;

import java.time.LocalDateTime;
import java.util.List;

//import org.springframework.validation.FieldError;
// Dto class is helps to get the frondend
public class ErrorResponseDto {

	
	private String msg;
	private String responseStatus;
	private LocalDateTime timestamp;
	private List<String>errors;
	
	public ErrorResponseDto(String msg, String responseStatus, LocalDateTime timestamp, List<String> errors) {
		super();
		this.msg = msg;
		this.responseStatus = responseStatus;
		this.timestamp = timestamp;
		this.errors=errors;
		
		
	}
	
	public ErrorResponseDto(String msg, String responseStatus, LocalDateTime timestamp) {
		
		this.msg = msg;
		this.responseStatus = responseStatus;
		this.timestamp = timestamp;
	}

	

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}

	

	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getResponseStatus() {
		return responseStatus;
	}
	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
}
