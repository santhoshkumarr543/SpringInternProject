package com.hcltech.service;

import java.util.List;

import com.hcltech.entity.Student;

public interface IStudentService {

	List<Student>getAll();
	boolean addStudent(Student student);
	boolean updateStudent(Student student);
	boolean deleteStudent(Integer studId);
}
