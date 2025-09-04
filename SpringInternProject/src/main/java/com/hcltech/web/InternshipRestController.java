package com.hcltech.web;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import com.hcltech.dao.InternshipRepo;
import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.dto.InternshipDto;
import com.hcltech.dto.SuccessResponseDto;
import com.hcltech.entity.Company;
import com.hcltech.entity.Internship;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.exception.ValidationException;
import com.hcltech.service.InternServiceImpl;

import jakarta.validation.Valid;

@RestController
public class InternshipRestController {

	@Autowired
	private InternServiceImpl internService;
	
	@Autowired
	private InternshipRepo internRepo;
	
	@CrossOrigin
	@GetMapping("/viewallintern")
	public List<Internship>viewall(){
		return internService.getAll();
	}
	

	@CrossOrigin
    @GetMapping("/viewinternshipByCompanyName/{name}")
    public List<Internship> getInternshipsByCompanyName(@PathVariable String name) {
		List<Internship>list=internRepo.findByCompanyName(name);
    	if(list.isEmpty())
    		throw new IDNotFoundException("No InternShip available");
        return internRepo.findByCompanyName(name);
    }

	@CrossOrigin
	@PostMapping("/addintern")
	public SuccessResponseDto addintern(@Valid @RequestBody InternshipDto internDto,BindingResult br) {
		if(br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}
		Internship intern=new Internship();
		intern.setInternId(internDto.getInternId());
		intern.setTitle(internDto.getTitle());
		intern.setDuration(internDto.getDuration());
		intern.setStipend(internDto.getStipend());
		intern.setDesc(internDto.getDesc());
		
		Company com=new Company();
		com.setCompanyId(internDto.getComapanyId());
		intern.setCompany(com);
		
		internService.addIntern(intern);
		return new SuccessResponseDto("Intern Added Successfully");
	}
	
	@CrossOrigin
	@PutMapping("/updateintern")
	public SuccessResponseDto updateintern(@Valid @RequestBody InternshipDto internDto,BindingResult br) {
		if(br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}
		Internship intern=new Internship();
		intern.setInternId(internDto.getInternId());
		intern.setTitle(internDto.getTitle());
		intern.setDuration(internDto.getDuration());
		intern.setStipend(internDto.getStipend());
		intern.setDesc(internDto.getDesc());
		
		Company com=new Company();
		com.setCompanyId(internDto.getComapanyId());
		intern.setCompany(com);
		
		internService.updateIntern(intern);
		return new SuccessResponseDto("Intern Updated Successfully");
	}
	
	@CrossOrigin
	@DeleteMapping("/deleteintern/{id}")
	public SuccessResponseDto deleteintern(@PathVariable("id") Integer InternId) {
		internService.deleteIntern(InternId);
		return new SuccessResponseDto("Intern Deleted Successfully");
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
