package com.cjc.app.RestContrroler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.Service.StudentService;
import com.cjc.app.model.Student;

@RestController
public class StudentController {

	@Autowired
	StudentService studentservice;
	
	@PostMapping(value="/addStudent")
	public Student addStudent(@RequestBody Student student) {
		Student saveStudent=studentservice.addStudent(student);
	return saveStudent;
	}
}
