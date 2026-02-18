package com.example.Student_Management_Portal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class StudentManagementPortalApplicationTests {
	@Autowired
	StudentService studentService;
	@Test
	void contextLoads() {
	}
	@BeforeEach
	public void addStudent(){
		studentService.addStudent(new Student(1,20,"santosh","EEE"));
		studentService.addStudent(new Student(2,21,"pavan","CSE"));
		studentService.addStudent(new Student(3,22,"naveen","ECE"));
	}

	@Test
	public void getStudent(){
		Student expected = new Student(1,20,"santosh","EEE");
		Student original = studentService.getStudentDetails(1);
		Assertions.assertEquals(expected.getAge(),original.getAge());
		Assertions.assertEquals(expected.getCourse(),original.getCourse());
		Assertions.assertEquals(expected.getAdmnNo(),original.getAdmnNo());
		Assertions.assertEquals(expected.getName(),original.getName());
	}


}
