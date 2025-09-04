package com.hcltech.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="interview")
public class Interview {

	@Id
	@Column(name="interview_id")
	private Integer InterviewId;
	
	@ManyToOne
	@JoinColumn(name="application_id", referencedColumnName="application_id")
	private Application app;
	
	@Column(name="scheduled_date")
	private LocalDate date;
	
	@Column(name="result")
	private String result;
	
	@Column(name="mode")
	private String mode;

	public Integer getInterviewId() {
		return InterviewId;
	}

	public void setInterviewId(Integer interviewId) {
		InterviewId = interviewId;
	}

	

	public Application getApp() {
		return app;
	}

	public void setApp(Application app) {
		this.app = app;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	@Override
	public String toString() {
		return "Interview [InterviewId=" + InterviewId + ", app=" + app + ", date=" + date + ", result=" + result
				+ ", mode=" + mode + "]";
	}

	
	
	
}
