package com.example.Student_Management_Portal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;

    // add the student information
    @PostMapping("/add_info")
    public ResponseEntity addStudent(@RequestBody Student student){
        String response = studentService.addStudent(student);
        return new ResponseEntity(response, HttpStatus.CREATED);
    }

    // get the student information using admnNo (RequestParam)
    @GetMapping("/get_info")
    public ResponseEntity getStudentDetails(@RequestParam("id") int admnNo){
        Student s = studentService.getStudentDetails(admnNo);
        if(s == null){
            return new ResponseEntity("student not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity(s,HttpStatus.ACCEPTED);
    }

    // get the student information using admn_No (PathVariable)
    @GetMapping("/get_info/{id}")
    public ResponseEntity getStudentByPathVariable(@PathVariable("id") int admnNo){
        Student s = studentService.getStudentByPathVariable(admnNo);
        if(s == null){
            return new ResponseEntity("student not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity(s,HttpStatus.ACCEPTED);
    }

    //Delete Student By admnNo
    @DeleteMapping("/delete_info/{id}")
    public ResponseEntity removeStudent(@PathVariable("id") int admnNo){
        boolean s = studentService.removeStudent(admnNo);
        if(!s){
            return new ResponseEntity("student not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity("student removed successfully",HttpStatus.OK);
    }

    // update the student Course using admnNo
    @PutMapping("/update_info/{id}/course")
    public ResponseEntity updateStudentDetails(@PathVariable("id") int admnNo,@RequestParam("course") String course){
        Student s = studentService.updateStudentDetails(admnNo,course);
        if(s == null){
            return new ResponseEntity("Student not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity(s,HttpStatus.OK);
    }

    @PutMapping("/update_info/{id}")
    public ResponseEntity updateStudentDetails(@PathVariable("id") int admnNo,@RequestBody Student student){
        Student s = studentService.updateStudentDetails(admnNo,student);
        if(s == null){
            return new ResponseEntity("Student not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity(s,HttpStatus.OK);
    }

//    //it will return total no of students who age is greter than age(variable)
    @GetMapping("/get_no")
    public ResponseEntity getNoOfStudents(@RequestParam("age") int age){
       int count = studentService.getNoOfStudents(age);
       if(count == 0){
           return new ResponseEntity("There are no students older than "+age ,HttpStatus.NOT_FOUND);
       }
       return new ResponseEntity("the total no of students :"+count,HttpStatus.OK);
    }
}
