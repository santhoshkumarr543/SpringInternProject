package com.hcltech.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcltech.entity.Application;
import com.hcltech.entity.Internship;

public interface InternshipRepo extends JpaRepository<Internship,Integer>{

	List<Internship> findByCompanyName(String name);


}
