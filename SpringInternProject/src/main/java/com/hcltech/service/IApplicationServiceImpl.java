package com.hcltech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.dao.ApplicationRepo;
import com.hcltech.dao.InternshipRepo;
import com.hcltech.dao.StudentRepo;
import com.hcltech.entity.Application;

import com.hcltech.entity.Internship;
import com.hcltech.entity.Student;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;


import jakarta.transaction.Transactional;

@Service
@Transactional
public class IApplicationServiceImpl implements IApplicationService{

	@Autowired
	private ApplicationRepo appRepo;
	
	@Autowired
	private StudentRepo studentRepo;
	
	@Autowired
	private InternshipRepo internRepo;
	
	@Override
	public List<Application> getAll() {
		
		return appRepo.findAll();
	}

	@Override
	public boolean addApp(Application app) {
		Optional<Application>optapp=appRepo.findById(app.getAppId());
		if(optapp.isPresent())
			throw new IDAlreadyExistException("Application Already Exist");
		Optional<Student>optstud=studentRepo.findById(app.getStud().getStudentId());
		if(optstud.isEmpty())
			throw new IDNotFoundException("Student ID Not Found");
		Optional<Internship>optin=internRepo.findById(app.getIntern().getInternId());
		if(optin.isEmpty())
			throw new IDNotFoundException("Intern ID Not Found");
		appRepo.save(app);
		return true;
	}

	@Override
	public boolean updateStatus(Integer AppId,String newStatus) {
		Optional<Application>optapp=appRepo.findById(AppId);
		if(optapp.isEmpty())
			throw new  IDNotFoundException("Application ID Not Found");
		Application app=optapp.get();
		app.setStatus(newStatus);
		appRepo.save(app);
		return true;
	}

	

	@Override
	public List<Application> getAppByStuId(Integer studId) {
		
		Student stud=new Student();
		stud.setStudentId(studId);
		List<Application>lst=appRepo.findByStud(stud);
		if(lst.isEmpty())
			throw new IDNotFoundException("Student Not Found");
        return lst;
	}

	@Override
	public List<Application> getAppByInternId(Integer InternId) {
		
		Internship intern=new Internship();
		intern.setInternId(InternId);
		List<Application>lst=appRepo.findByIntern(intern);
		if(lst.isEmpty())
			throw new IDNotFoundException("Intership ID Not Found");
        return lst;
	}

	

	

}
