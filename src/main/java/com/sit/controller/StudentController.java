package com.sit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sit.model.Student;

@RestController
public class StudentController {
	
	@RequestMapping("/")
	public String prelogin() {
		return "this is the pre login page";
	}	
	
	@GetMapping("/login")
	public Student login() {
		Student stu = new Student();
		stu.setId(1);
		stu.setName("Krushna Bhaulal Devatwal");
		stu.setEmail("krushna@gmail.com");
		stu.setAddr("Akola");
		return stu;
	}
	
}
