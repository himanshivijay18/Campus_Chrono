package com.campus.fold;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface StudentRepository extends CrudRepository<Student, String>{

	
	public Student findByRollNoAndPassword(String rollNo , String password);
	Student findByRollNo(String rollNo);
	List<Student> findByRollNoContainingIgnoreCase(String keyword);
//	public int findNumberOfStudent();
long count();
}
