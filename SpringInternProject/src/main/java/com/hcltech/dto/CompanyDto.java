package com.hcltech.dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;

@Component
public class CompanyDto {
	
	@NotNull(message="Company Id is required")
	private Integer CompanyId;
	
	@NotNull(message="Name is required")
	private String name;
	
	@NotNull(message="Location is required")
	private String location;

	public Integer getCompanyId() {
		return CompanyId;
	}

	public void setCompanyId(Integer companyId) {
		CompanyId = companyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

}
