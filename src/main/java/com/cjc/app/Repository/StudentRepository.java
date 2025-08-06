package com.cjc.app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cjc.app.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
