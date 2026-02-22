package com.project.snowflake.controller;

import org.springframework.web.bind.annotation.RestController;

import com.project.snowflake.entity.Student;
import com.project.snowflake.repo.StudentRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin("*")
@RestController
public class StudentController {
	
	@Autowired
	private StudentRepo r;
 
	@GetMapping("student/getall")
	public List<Student> getall() {
		return r.findAll();
	}
	
	@PostMapping("student/add")
	public String save(@RequestBody Student s) {
		r.save(s);
		return "ok";
	}
}
