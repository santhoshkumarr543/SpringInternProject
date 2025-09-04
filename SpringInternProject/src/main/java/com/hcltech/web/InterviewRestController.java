package com.hcltech.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.hcltech.entity.Interview;
import com.hcltech.service.InterviewServiceImpl;

@RestController
public class InterviewRestController {

	@Autowired
	private InterviewServiceImpl interviewService;
	
}
