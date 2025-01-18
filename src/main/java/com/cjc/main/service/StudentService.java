package com.cjc.main.service;

import java.util.List;

import com.cjc.main.model.Student;

public interface StudentService {

	public void saveStudentDetails(Student st);

public	List<Student> searchStudentsByBatch(String batchNumber);

	public List<Student> getAllStudents();

	public Student getSingleStudent(int id);

	public void updateStudentFees(int studentid, double amount);


	List<Student> deleteStudent(Student s);

	public void changeStudenBatch(int studentid, String batchNumber);
	
}
