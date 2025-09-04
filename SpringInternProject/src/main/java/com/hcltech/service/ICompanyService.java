package com.hcltech.service;

import java.util.List;

import com.hcltech.entity.Company;


public interface ICompanyService {


	List<Company>getAll();
	boolean addCompany(Company company);
	boolean updateCompany(Company company);
	boolean deleteCompany(Integer comId);
	
}
