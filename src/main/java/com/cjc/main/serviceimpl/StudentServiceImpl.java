package com.cjc.main.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.main.model.Student;
import com.cjc.main.repository.StudentRepository;
import com.cjc.main.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired 
	private StudentRepository sr;
	
	@Override
	public void saveStudentDetails(Student st) {
		// TODO Auto-generated method stub
		sr.save(st);
	}

	@Override
	public List<Student> getAllStudents(){
		return sr.findAll();
	}

	@Override
	public List<Student> searchStudentsByBatch(String batchNumber) {
		// TODO Auto-generated method stub
		List<Student> batchStudents = sr.findAllByBatchNumber(batchNumber);
		return batchStudents;
	}

	@Override
	public Student getSingleStudent(int id) {
		// TODO Auto-generated method stub
		Optional<Student> opStudent = sr.findById(id);
		return opStudent.get();
	}

	@Override
	public void updateStudentFees(int studentid, double amount) {
		Optional<Student> opStudent = sr.findById(studentid);
		Student st= opStudent.get();
		st.setFeesPaid(st.getFeesPaid()+amount);
		sr.save(st);
	}

	@Override
	public List<Student> deleteStudent(Student s) {
		sr.delete(s);
		return getAllStudents();
	}

	@Override
	public void changeStudenBatch(int studentid, String batchNumber) {
		
		Optional<Student> opStud = sr.findById(studentid);
		Student st=opStud.get();
		st.setBatchNumber(batchNumber);
            sr.save(st);
	
	}
	
}
