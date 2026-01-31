package com.students.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import com.students.entity.Student;
import com.students.repository.StudentReository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
public class StudentController {

	@Autowired
	StudentReository studentReository;

	// GET ALL THE STUDENTS
	@GetMapping("/students")
	public List<Student> getAllStudents() {

		List<Student> students = studentReository.findAll();
		return students;
	}

	// GET STUDENT BY ID
	@GetMapping("students/{id}")
	public Student getStudent(@PathVariable Integer id) {
		Student student = studentReository.findById(id).get();
		return student;

	}
	
	//CREATE STUDENT
	@PostMapping("/student/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createStudent(@RequestBody Student student) {
		studentReository.save(student);
	}

	//UPDATE STUDENT
	@PutMapping(value = "/student/update/{id}")
	public Student updateStudent(@PathVariable Integer id) {
		Student student = studentReository.findById(id).get();
		student.setName("Shrinivas");
		student.setPercentage(6);
		student.setBranch("CO");
		studentReository.save(student);
		return student;
	}

	//DELETE STUDENT BY ID
	@DeleteMapping("/student/delete/{id}")
	public void removeStudent(@PathVariable Integer id) {
		Student student = studentReository.findById(id).get();
		studentReository.delete(student);
	}
}
