package com.hcltech;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.hcltech.dao.StudentRepo;
import com.hcltech.entity.Student;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.service.IStudentServiceImpl;

@SpringBootTest
public class StudentServiceTest {

	@Mock
	StudentRepo studentRepo;
	
	@InjectMocks
	IStudentServiceImpl service;
	
	@Test
	public void testAddStudent() {
		Student stud=new Student();
		Mockito.when(studentRepo.save(stud)).thenReturn(stud);
		service.addStudent(stud);
		Mockito.verify(studentRepo).save(stud);
	}
	
	@Test
	public void testAddStudent2() {
		Optional<Student>opt=Optional.of(new Student());
		Student stud=new Student();
		
		Mockito.when(studentRepo.findById(102)).thenReturn(opt);
		Assertions.assertThrows(IDAlreadyExistException.class,()->service.addStudent(stud));
		Mockito.verify(studentRepo).findById(102);
	}
	
	@Test
	public void testAddStudent3() {
		Optional<Student>opt=Optional.of(new Student());
		Student stud=new Student();
		Mockito.when(studentRepo.findById(101)).thenReturn(Optional.empty());
		Mockito.when(studentRepo.findByEmail("san@email.com")).thenReturn(opt);
		Assertions.assertThrows(IDAlreadyExistException.class,()->service.addStudent(stud));
		Mockito.verify(studentRepo).findById(101);
		Mockito.verify(studentRepo).findByEmail("san@email.com");
			
	}
	
	@Test
	public void testDeleteStudent() {
	    Integer studId = 999;
	    Mockito.when(studentRepo.findById(studId)).thenReturn(Optional.empty());
	    Assertions.assertThrows(IDNotFoundException.class, () -> service.deleteStudent(studId));
	    Mockito.verify(studentRepo).findById(studId);
	}
	

	 @Test
	 public void testUpdateStudent() {
	        Student student = new Student();
	        student.setStudentId(101);
	        student.setName("Priya");
	        Mockito.when(studentRepo.findById(101)).thenReturn(Optional.of(student));
	        boolean result = service.updateStudent(student);
            Assertions.assertTrue(result);
	        Mockito.verify(studentRepo).save(student);
	 }
}
