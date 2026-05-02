package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	StudentRepository ref;
	
	@Autowired
	public StudentController(StudentRepository ref) {
		this.ref=ref;
	}
	
	@GetMapping("/insert")
	public String storesStudent()
	{
		Student s1 = new Student("Sahana",90,"Saha");
		ref.save(s1);
		return "Student stored in DB";
	}
}
