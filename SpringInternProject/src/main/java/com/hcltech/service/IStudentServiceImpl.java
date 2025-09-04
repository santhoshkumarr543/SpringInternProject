package com.hcltech.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.dao.StudentRepo;
import com.hcltech.entity.Student;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class IStudentServiceImpl implements IStudentService {

	@Autowired
	private StudentRepo studentRepo;
	
	@Override
	public List<Student> getAll() {
		
		return studentRepo.findAll();
	}

	@Override
	public boolean addStudent(Student student) {

		Optional<Student> optstud =studentRepo.findById(student.getStudentId());
		if(optstud.isPresent())
			throw new IDAlreadyExistException("Student Already Exist");
		optstud=studentRepo.findByEmail(student.getEmail());
		if(optstud.isPresent())
			throw new IDAlreadyExistException("Email Already Exist");
		studentRepo.save(student);
		return true;
	}

	@Override
	public boolean updateStudent(Student student) {
	    Optional<Student>optstu=studentRepo.findById(student.getStudentId());
	    if(optstu.isEmpty())
	    	throw new IDNotFoundException("Student Id Not Found ");
	    studentRepo.save(student);
		return true;
	}

	
	
	@Override
	public boolean deleteStudent(Integer studId) {
		 Optional<Student>optstu=studentRepo.findById(studId);
		 if(optstu.isEmpty())
		    throw new IDNotFoundException("Student Id Not Found ");
		 studentRepo.deleteById(studId);
		 return true;
	}

}
