package com.hcltech.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcltech.entity.Company;

@Repository
public interface CompanyRepo extends JpaRepository<Company,Integer>{

	

	List<Company> findByNameContainingIgnoreCase(String name);

}
