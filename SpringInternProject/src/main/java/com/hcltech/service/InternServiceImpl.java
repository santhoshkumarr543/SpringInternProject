package com.hcltech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.dao.CompanyRepo;
import com.hcltech.dao.InternshipRepo;
import com.hcltech.entity.Company;
import com.hcltech.entity.Internship;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class InternServiceImpl implements InternService {

	@Autowired
	private InternshipRepo internRepo;
	
	@Autowired
	private CompanyRepo companyRepo;
	
	@Override
	public List<Internship> getAll() {
		
		return internRepo.findAll() ;
	}

	@Override
	public boolean addIntern(Internship internship) {
		Optional<Internship>opint=internRepo.findById(internship.getInternId());
		if(opint.isPresent())
			throw new IDAlreadyExistException("Internship ID Already Exist");
		internRepo.save(internship);
		return true;
	}

	@Override
	public boolean updateIntern(Internship internship) {
		Optional<Internship>opint=internRepo.findById(internship.getInternId());
		if(opint.isEmpty())
			throw new IDNotFoundException("Internship ID Not Found");
		Optional<Company>optcom=companyRepo.findById(internship.getCompany().getCompanyId());
		if(optcom.isEmpty())
			throw new IDNotFoundException("Company Id Not Found");
		internRepo.save(internship);
		return true;
	}

	@Override
	public boolean deleteIntern(Integer id) {
		Optional<Internship>opint=internRepo.findById(id);
		if(opint.isEmpty())
			throw new IDNotFoundException("Internship Not Found");
		internRepo.deleteById(id);
		return true;
	}

}
