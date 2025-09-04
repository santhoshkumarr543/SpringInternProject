package com.hcltech.service;

import java.util.List;

import com.hcltech.entity.Internship;

public interface InternService  {

	List<Internship>getAll();
	boolean addIntern(Internship internship);
	boolean updateIntern(Internship internship);
	boolean deleteIntern(Integer id);

}
