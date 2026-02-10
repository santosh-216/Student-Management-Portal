package com.example.Student_Management_Portal;

import org.springframework.stereotype.Repository;

import java.util.HashMap;

@Repository
public class StudentRepository {

    // to Store info information primary key and student object
    HashMap<Integer,Student> studentsDb = new HashMap<>();

    public String addStudent(Student s){
        if(studentsDb.containsKey(s.getAdmnNo())){
            return "student already found";
        }
        studentsDb.put(s.getAdmnNo(),s);
        return "student added succeessfully";
    }

    public Student getStudentDetails(int admiNO) {
        return studentsDb.get(admiNO);
    }

    public Student getStudentByPathVariable(int adminNo){
        return studentsDb.get(adminNo);
    }

    public boolean removeStudent(int admnNo){
        if(!studentsDb.containsKey(admnNo)){
            return false;
        }
        studentsDb.remove(admnNo);
        return true ;
    }

    public Student updateStudentDetails(int admnNo,String course){
        if(!studentsDb.containsKey(admnNo)){
            return null;
        }
        studentsDb.get(admnNo).setCourse(course);
        return studentsDb.get(admnNo);
    }

    public Student updateStudentDetails(int admnNo,Student student){
        if(!studentsDb.containsKey(admnNo)){
            return null;
        }
        studentsDb.get(admnNo).setCourse(student.getCourse());
        return studentsDb.get(admnNo);
    }

    public int getNoOfStudents(int age){
        int count = 0;
        for(int key : studentsDb.keySet()){
            if(studentsDb.get(key).getAge()>age){
                count++;
            }
        }
        return count;
    }

}
