package com.hcltech.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="application")
public class Application {

	@Id
	@Column(name="application_id")
	private Integer appId;
	
	@Column(name="applied_date")
	private LocalDate date;
	
	@Column(name="status")
	private String status;
	
	@ManyToOne
	@JoinColumn(name="student_id", referencedColumnName="student_id")
	private Student stud;
	
	@ManyToOne
	@JoinColumn(name="internship_id", referencedColumnName="internship_id")
	private Internship intern;

	public Integer getAppId() {
		return appId;
	}

	public void setAppId(Integer appId) {
		this.appId = appId;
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

	public Student getStud() {
		return stud;
	}

	public void setStud(Student stud) {
		this.stud = stud;
	}

	public Internship getIntern() {
		return intern;
	}

	public void setIntern(Internship intern) {
		this.intern = intern;
	}

	@Override
	public String toString() {
		return "Application [appId=" + appId + ", date=" + date + ", status=" + status + ", stud=" + stud + ", intern="
				+ intern + "]";
	}
	
	
	
}
