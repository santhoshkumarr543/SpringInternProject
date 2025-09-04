package com.hcltech.web;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hcltech.dao.CompanyRepo;
import com.hcltech.dto.CompanyDto;
import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.dto.SuccessResponseDto;
import com.hcltech.entity.Company;
import com.hcltech.exception.IDAlreadyExistException;
import com.hcltech.exception.IDNotFoundException;
import com.hcltech.exception.ValidationException;
import com.hcltech.service.ICompanyServiceImpl;

import jakarta.validation.Valid;

@RestController
public class CompanyRestController {

	@Autowired
	private ICompanyServiceImpl companyService;
	
	@Autowired
	private CompanyRepo companyRepo;
	
	@CrossOrigin
	@GetMapping("/viewallcompany")
	public List<Company>viewall(){
		return companyService.getAll();
	}
	
    @CrossOrigin
    @GetMapping("/viewcompanyByName/{name}")
    public List<Company> searchCompanyByName(@PathVariable String name) {
    	List<Company>list=companyRepo.findByNameContainingIgnoreCase(name);
    	if(list.isEmpty())
    		throw new IDNotFoundException("Company Name Not Found");
        return companyRepo.findByNameContainingIgnoreCase(name);
    }
	
    @CrossOrigin
	@PostMapping("/addcompany")
	public SuccessResponseDto addcompany(@Valid @RequestBody CompanyDto companyDto ,BindingResult br) {
		if(br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}
		Company com=new Company();
		com.setCompanyId(companyDto.getCompanyId());
		com.setName(companyDto.getName());
		com.setLocation(companyDto.getLocation());
		companyService.addCompany(com);
		return new SuccessResponseDto("Company Added Successfully");
	}
	
	@PutMapping("/updatecompany")
	public SuccessResponseDto updateCompany(@Valid @RequestBody CompanyDto companyDto,BindingResult br) {
		if(br.hasErrors()) {
			throw new ValidationException(br.getFieldErrors());
		}
		Company com=new Company();
		com.setCompanyId(companyDto.getCompanyId());
		com.setName(companyDto.getName());
		com.setLocation(companyDto.getLocation());
		companyService.updateCompany(com);
		return new SuccessResponseDto("Company Updated Successfully");
	}
	
	@CrossOrigin
	@DeleteMapping("/deletecompany/{cid}")
	public SuccessResponseDto deletecompany(@PathVariable("cid")Integer comId) {
		companyService.deleteCompany(comId);
		return new SuccessResponseDto("Company Deleted Successfully");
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
