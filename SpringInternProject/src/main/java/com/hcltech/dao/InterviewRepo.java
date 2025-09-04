package com.hcltech.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcltech.entity.Interview;

@Repository
public interface InterviewRepo extends JpaRepository<Interview,Integer> {

	

	
}
