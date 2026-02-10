package com.example.Student_Management_Portal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;

    public String addStudent(Student student){
        return studentRepository.addStudent(student);
    }

    public Student getStudentDetails(int admnNo){
        return studentRepository.getStudentDetails(admnNo);
    }

    public Student getStudentByPathVariable(int admnNo){
        Student s = studentRepository.getStudentByPathVariable(admnNo);
        return s;
    }

    public boolean removeStudent(int admnNo){
        return studentRepository.removeStudent(admnNo);
    }

    public Student updateStudentDetails(int admnNo,String course){
        return studentRepository.updateStudentDetails(admnNo,course);
    }

    public Student updateStudentDetails(int admnNo,Student student){
        return studentRepository.updateStudentDetails(admnNo,student);
    }
    public int getNoOfStudents(int age){
        return studentRepository.getNoOfStudents(age);
    }

}
