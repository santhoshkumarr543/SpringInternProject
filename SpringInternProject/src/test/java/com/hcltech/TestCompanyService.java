package com.hcltech;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.hcltech.dao.CompanyRepo;
import com.hcltech.entity.Company;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.service.ICompanyServiceImpl;

@SpringBootTest
public class TestCompanyService {
	
	@Mock
	CompanyRepo companyRepo;
	
	@InjectMocks
	ICompanyServiceImpl service;
	
	@Test
	public void testAddCompany() {
		Company com=new Company();
		com.setCompanyId(1);
		com.setName("HCl");
		com.setLocation("Chennai");
		
		Mockito.when(companyRepo.save(com)).thenReturn(com);
		service.addCompany(com);
		Mockito.verify(companyRepo).save(com);
		
	}
	
	
	@Test
	public void testAddCompany2() {
		Optional<Company>opt=Optional.of(new Company());
		Company com=new Company();
		com.setCompanyId(1);
		com.setName("HCl");
		com.setLocation("Chennai");
		
		Mockito.when(companyRepo.findById(1)).thenReturn(opt);
		Assertions.assertThrows(IDAlreadyExistException.class,()->service.addCompany(com));
		Mockito.verify(companyRepo).findById(1);
		
		
	}
	
	
	
	@Test
	public void testDeleteCompany() {
		
		Integer comId=111;
		Mockito.when(companyRepo.findById(comId)).thenReturn(Optional.empty());
		Assertions.assertThrows(IDNotFoundException.class,()->service.deleteCompany(comId));
		Mockito.verify(companyRepo).findById(comId);
		
	}
	
	

}
