package com.hcltech.dto;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotNull;

@Component
public class InternshipDto {

	@NotNull(message="Intern Id is required")
	private Integer InternId;
	
	@NotNull(message="title is required")
	private String title;
	
	@NotNull(message="Duration is required")
	private String duration;
	
	@NotNull(message="stipend is required")
	private Integer stipend;
	
	@NotNull(message="Description is required")
	private String desc;
	
	@NotNull(message="Company Id is required")
	private Integer ComapanyId;

	public Integer getInternId() {
		return InternId;
	}

	public void setInternId(Integer internId) {
		InternId = internId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public Integer getStipend() {
		return stipend;
	}

	public void setStipend(Integer stipend) {
		this.stipend = stipend;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public Integer getComapanyId() {
		return ComapanyId;
	}

	public void setComapanyId(Integer comapanyId) {
		ComapanyId = comapanyId;
	}

	
}
