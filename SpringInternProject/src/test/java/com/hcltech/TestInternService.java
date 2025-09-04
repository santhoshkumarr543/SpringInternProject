package com.hcltech;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hcltech.dao.InternshipRepo;
import com.hcltech.entity.Company;
import com.hcltech.entity.Internship;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.service.InternServiceImpl;

@SpringBootTest
public class TestInternService {

	@Mock
	private InternshipRepo repo;
	
	@InjectMocks
	private InternServiceImpl service;
	
	
	@Test
	public void testAddIntern() {
		Internship intern=new Internship(); 
		
		Mockito.when(repo.save(intern)).thenReturn(intern);
		service.addIntern(intern);
		Mockito.verify(repo).save(intern);
		
	}
	

	@Test
	public void testDeleteIntern() {
		
		Integer internId=111;
		Mockito.when(repo.findById(internId)).thenReturn(Optional.empty());
		Assertions.assertThrows(IDNotFoundException.class,()->service.deleteIntern(internId));
		Mockito.verify(repo).findById(internId);
		
	}
	
	
}
