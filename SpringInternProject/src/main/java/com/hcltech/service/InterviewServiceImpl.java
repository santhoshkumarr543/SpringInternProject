package com.hcltech.service;



import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.dao.InterviewRepo;
import com.hcltech.entity.Interview;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class InterviewServiceImpl implements InterviewService {
	
	@Autowired
	private InterviewRepo interviewRepo;

	@Override
	public boolean updateResult(Integer interviewId, String result) {
		
		return false;
	}

	@Override
	public boolean ScheduledInterview(Integer appId, LocalDate date, String mode) {
		
		return false;
	}

	@Override
	public List<Interview> getInterviewByStud(Integer StuId) {
		
		return null;
	}

	@Override
	public List<Interview> getInterviewByIntern(Integer interId) {
		
		return null;
	}

}
