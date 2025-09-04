package com.hcltech.dto;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;

@Component
public class ApplicationDto {

	@NotNull(message="Application ID is required")
	private Integer AppId;
	
	@NotNull(message="Student ID is required")
	private Integer StudId;
	
	@NotNull(message="Intern ID is required")
	private Integer InternId;
	
	@NotNull(message="Date is required")
	private LocalDate date;
	
	@NotNull(message="Status is required")
	private String status;

	public Integer getAppId() {
		return AppId;
	}

	public void setAppId(Integer appId) {
		AppId = appId;
	}

	public Integer getStudId() {
		return StudId;
	}

	public void setStudId(Integer studId) {
		StudId = studId;
	}

	public Integer getInternId() {
		return InternId;
	}

	public void setInternId(Integer internId) {
		InternId = internId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
}
