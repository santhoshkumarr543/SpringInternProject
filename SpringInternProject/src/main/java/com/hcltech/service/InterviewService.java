package com.hcltech.service;

import java.time.LocalDate;
import java.util.List;

import com.hcltech.entity.Interview;

public interface InterviewService {

	boolean updateResult(Integer interviewId,String result);
	boolean ScheduledInterview(Integer appId,LocalDate date,String mode);
	List<Interview>getInterviewByStud(Integer StuId);
	List<Interview>getInterviewByIntern(Integer interId);
}