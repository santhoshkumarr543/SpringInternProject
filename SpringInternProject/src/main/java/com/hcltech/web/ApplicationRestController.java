package com.hcltech.web;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hcltech.dto.ApplicationDto;
import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.dto.SuccessResponseDto;
import com.hcltech.entity.Application;
import com.hcltech.entity.Internship;
import com.hcltech.entity.Student;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.exception.ValidationException;
import com.hcltech.service.IApplicationServiceImpl;

import jakarta.validation.Valid;

@RestController
public class ApplicationRestController {

	@Autowired
	private IApplicationServiceImpl appService;
	
	@CrossOrigin
	@GetMapping("/viewallapplications")
	public List<Application>viewAllapp(){
		return appService.getAll();
	}
	
	@CrossOrigin
	@PostMapping("/addApplication")
	public SuccessResponseDto addApplication(@Valid @RequestBody ApplicationDto appDto,BindingResult br) {
		if(br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}
		Application app=new Application();
		app.setAppId(appDto.getAppId());
	    app.setDate(appDto.getDate());
	    app.setStatus(appDto.getStatus());
	    
	    Student stud=new Student();
	    stud.setStudentId(appDto.getStudId());
	    app.setStud(stud);
	    
	    Internship intern=new Internship();
	    intern.setInternId(appDto.getInternId());
	    app.setIntern(intern);
	    
	    appService.addApp(app);
	    return new SuccessResponseDto("Application added Successfully");
	    	
	}
	

	@GetMapping("/viewAppByIntern/{id}")
	public List<Application>viewAppByInternId(@PathVariable("id")Integer InternId){
		return appService.getAppByInternId(InternId);
	}
	
	@CrossOrigin
	@GetMapping("/viewAppByStud/{sid}")
	public List<Application>viewAppByStudId(@PathVariable("sid")Integer studId){
		return appService.getAppByStuId(studId);
	}
	
	@CrossOrigin
	@PutMapping("/updatestatus/{id}")
	public SuccessResponseDto updatestatus(@PathVariable("id") Integer AppId,@RequestParam String newStatus) {
	    appService.updateStatus(AppId,newStatus);
	    return new SuccessResponseDto("Status Updated Successfully");
		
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
	
	@ExceptionHandler(exception=IDAlreadyExistException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponseDto handleIDAlreadyExistException(IDAlreadyExistException ex) {
		return new ErrorResponseDto(ex.getMessage(),HttpStatus.BAD_REQUEST.toString(),LocalDateTime.now());
	}
	

	@ExceptionHandler(exception=IDNotFoundException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponseDto handleIDNotFoundException(IDNotFoundException ex) {
		return new ErrorResponseDto(ex.getMessage(),HttpStatus.BAD_REQUEST.toString(),LocalDateTime.now());
	}
	
}
