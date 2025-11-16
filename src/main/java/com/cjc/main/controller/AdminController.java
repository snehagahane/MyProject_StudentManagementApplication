package com.cjc.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.main.model.Student;
import com.cjc.main.service.StudentService;

@Controller
public class AdminController {

	@Autowired private StudentService ss;
	
	@RequestMapping("/")
	public String preLogin() {
		System.out.println("Sneha");
		return "login";
	}
	
	@RequestMapping("/login")
	public String onlogin(@RequestParam String username, @RequestParam String password,Model m)
	{
		if(username.equals("admin") && password.equals("admin123"))
		{
			List<Student> students= ss.getAllStudents();
		m.addAttribute("data",students);
			return "adminscreen";
		}
		else{
			m.addAttribute("login_fail","Enter valid login details you enter wrong details");
			return "login";
		}
		
	}
	@RequestMapping("/enroll_student")
	public String saveStudent(@ModelAttribute Student student,Model m)
	{		
		ss.saveStudentDetails(student);
		List<Student> students= ss.getAllStudents();
		m.addAttribute("data",students);
		return "adminscreen";
	}
	
	@RequestMapping("/search")
	public String getBatchStudent(@RequestParam String batchNumber,Model m)
	{
		List<Student> result=ss.searchStudentsByBatch(batchNumber);
		if(result.size()>0)
		
		{
			m.addAttribute("data", result);
		}else
		{
			List<Student> students = ss.getAllStudents(); 
             m.addAttribute("data", students);
             m.addAttribute("message", "No records are available for the batch '" +batchNumber +"'...!");            
		}
		return "adminscreen";
	}
	
	@RequestMapping("/fees")
	public String onFees(@RequestParam int id,Model m)
	{		
		Student st= ss.getSingleStudent(id);
		m.addAttribute("st",st);
		return "fees";
	}
	
	@RequestMapping("/payfees")
	public String payFees(@RequestParam int studentid,@RequestParam double amount,Model m)
	{		
		ss.updateStudentFees(studentid,amount);
		List<Student> students= ss.getAllStudents();
		m.addAttribute("data",students);
		return "adminscreen";
	}
	
	@RequestMapping("/remove")
	public String deleteStudent(@RequestParam int id, Model m)
	{	
		Student std = ss.getSingleStudent(id);
		List<Student> st= ss.deleteStudent(std);
		m.addAttribute("data",st);
		return "adminscreen";
	}
	@RequestMapping("/batch")
	public void shiftBatch(@RequestParam int id ,Model m)
	{
		Student std = ss.getSingleStudent(id);
		m.addAttribute("data", std);
	}
	@RequestMapping("/changeBatch")
	public String onChangeBathc(@RequestParam int studentid,@RequestParam String batchNumber , Model m)
	{     ss.changeStudenBatch(studentid,batchNumber);
	List<Student> students= ss.getAllStudents();
	m.addAttribute("data",students);
		
		return "adminscreen";
	}
}
