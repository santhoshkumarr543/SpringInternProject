package com.hcltech.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="internship")
public class Internship {

	@Id
	@Column(name="internship_id")
	private Integer InternId;
	
	@Column(name="title")
	private String title;
	

	@Column(name="duration")
	private String duration;
	

	@Column(name="stipend")
	private Integer stipend;
	

	@Column(name="description")
	private String desc;
	

	@ManyToOne
	@JoinColumn(name="company_id", referencedColumnName="company_id")
	private Company company;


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


	public Company getCompany() {
		return company;
	}


	public void setCompany(Company company) {
		this.company = company;
	}


	@Override
	public String toString() {
		return "Internship [InternId=" + InternId + ", title=" + title + ", duration=" + duration + ", stipend="
				+ stipend + ", desc=" + desc + ", company=" + company + "]";
	}
	
	
	
}
