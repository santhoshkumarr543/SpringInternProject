package com.hcltech.web;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hcltech.dao.StudentRepo;
import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.dto.StudentDto;
import com.hcltech.dto.StudentLoginDto;
import com.hcltech.dto.SuccessResponseDto;
import com.hcltech.entity.Student;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.exception.ValidationException;

import com.hcltech.service.IStudentServiceImpl;

import jakarta.validation.Valid;

@RestController
public class StudentRestController {

	@Autowired
	private IStudentServiceImpl studentService;

	@Autowired
	private StudentRepo studentRepo;
	
	@GetMapping("/viewallstudent")
	public List<Student>viewAll(){
		return studentService.getAll();
	}
	
	@CrossOrigin
	@PostMapping("/addstudent")
	public SuccessResponseDto addStudents(@Valid @RequestBody StudentDto studentDto,BindingResult br) {
		
		if(br.hasErrors())
			throw new ValidationException(br.getFieldErrors());
		Student stud=new Student();
		stud.setStudentId(studentDto.getStudId());
		stud.setName(studentDto.getName());
		stud.setEmail(studentDto.getEmail());
		stud.setDepartment(studentDto.getDept());
		stud.setYear(studentDto.getYear());
		studentService.addStudent(stud);
		return new SuccessResponseDto("Student Added Successfully");
		
	}
	
	
	@PutMapping("/updatestudent")
	public SuccessResponseDto updateStudent(@Valid @RequestBody StudentDto studentDto,BindingResult br) {
		
		if(br.hasErrors())
			throw new ValidationException(br.getFieldErrors());
		Student stud=new Student();
		stud.setStudentId(studentDto.getStudId());
		stud.setName(studentDto.getName());
		stud.setEmail(studentDto.getEmail());
		stud.setDepartment(studentDto.getDept());
		stud.setYear(studentDto.getYear());
		studentService.updateStudent(stud);
		return new SuccessResponseDto("Student Details Updated Successfully");
		
		
	}
	
	@DeleteMapping("/deleteStudent/{sid}")
	public SuccessResponseDto deleteStudent(@PathVariable("sid") Integer studId) {
		
		studentService.deleteStudent(studId);
		return new SuccessResponseDto ("Student Deleted Successfully");
	     
	}
	
	
	@ExceptionHandler(exception=ValidationException.class) 
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponseDto handleValidationException(ValidationException ex) {
		
		List<String>lst=new ArrayList<>();
		for(FieldError fr:ex.getErrors()) {
			lst.add(fr.getDefaultMessage());
		}
		return new ErrorResponseDto("Validation error",HttpStatus.BAD_REQUEST.toString(),LocalDateTime.now(),lst);
	}
	
	
	@ExceptionHandler(exception=IDNotFoundException.class) // locally handled....it handled in this classs only...it raised the exception from the same restcontroller only or class
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponseDto handleIDAlreadyExistsException(IDNotFoundException ex) {
		return new ErrorResponseDto(ex.getMessage(),HttpStatus.BAD_REQUEST.toString(),LocalDateTime.now());
	}
	
	
    @CrossOrigin
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody StudentLoginDto loginDto) {
	    String email = loginDto.getEmail();

	    Optional<Student> stud= studentRepo.findByEmail(email);
	    if (stud.isPresent()) {
	    	Student student = stud.get();
	        return ResponseEntity.ok(student);
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email");
	    }
	}

}
