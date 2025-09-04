package com.hcltech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.dao.CompanyRepo;
import com.hcltech.entity.Company;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ICompanyServiceImpl implements ICompanyService {

	@Autowired
    private CompanyRepo companyRepo;
	
	@Override
	public List<Company> getAll() {
		
		return companyRepo.findAll();
	}

	@Override
	public boolean addCompany(Company company) {
		Optional<Company>opcom=companyRepo.findById(company.getCompanyId());
		if(opcom.isPresent())
			throw new IDAlreadyExistException("Company ID Already Exist");
		companyRepo.save(company);
		return true;
	}

	@Override
	public boolean updateCompany(Company company) {
		Optional<Company>opcom=companyRepo.findById(company.getCompanyId());
		if(opcom.isEmpty())
			throw new IDNotFoundException("Comapny ID Not Found");
		companyRepo.save(company);
		return true;
	}

	@Override
	public boolean deleteCompany(Integer comId) {
		Optional<Company>opcom=companyRepo.findById(comId);
		if(opcom.isEmpty())
			throw new IDNotFoundException("Comapny ID Not Found");
		companyRepo.deleteById(comId);
		return true;
	}

	

}
