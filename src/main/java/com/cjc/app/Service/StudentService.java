package com.cjc.app.Service;

import org.springframework.stereotype.Service;

import com.cjc.app.model.Student;

@Service
public interface StudentService {

	Student addStudent(Student student);

}
