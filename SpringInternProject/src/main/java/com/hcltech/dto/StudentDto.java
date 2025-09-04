package com.hcltech.dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Component
public class StudentDto {

	@NotNull(message="Student Id is required")
	private Integer studId;
	
	@NotNull(message="Student Name is required")
	private String name;
	
	@NotNull(message="Student email is required")
	@Email
	private String email;
	
	@NotNull(message="Department is required")
	private String dept;
	
	@NotNull(message="year is required")
	private Integer year;

	public Integer getStudId() {
		return studId;
	}

	public void setStudId(Integer studId) {
		this.studId = studId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}
	
	
}
