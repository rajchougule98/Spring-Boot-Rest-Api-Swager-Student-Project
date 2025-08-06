package com.cjc.app.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.Repository.StudentRepository;
import com.cjc.app.model.Student;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	StudentRepository studentrepository;
	
	
	@Override
	public Student addStudent(Student student) {
		Student saveStudent = studentrepository.save(student);
		return saveStudent;
	}

}
