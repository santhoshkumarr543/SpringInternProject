package com.hcltech.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcltech.entity.Application;
import com.hcltech.entity.Internship;
import com.hcltech.entity.Student;

@Repository
public interface ApplicationRepo extends JpaRepository<Application,Integer>{


    List<Application> findByIntern(Internship intern);

    List<Application> findByStud(Student stud);



	
}
