package com.hcltech.service;

import java.util.List;

import com.hcltech.entity.Application;
import com.hcltech.entity.Internship;
import com.hcltech.entity.Student;

public interface IApplicationService {
	
	List<Application>getAll();
	boolean addApp(Application app);
	boolean updateStatus(Integer AppId,String Status);
	List<Application>getAppByInternId(Integer InternId);
	List<Application>getAppByStuId(Integer studId);
	
}
