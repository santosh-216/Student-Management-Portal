package com.example.Student_Management_Portal;

public class Student {
    private int admnNo;// primary key
    private int age;
    private String name;
    private String course;

    public Student() {
    }

    public Student(int admnNo, int age, String name, String course) {
        this.admnNo = admnNo;
        this.age = age;
        this.name = name;
        this.course = course;
    }

    public int getAdmnNo() {
        return admnNo;
    }

    public void setAdmnNo(int admnNo) {
        this.admnNo = admnNo;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student{" +
                "admnNo=" + admnNo +
                ", age=" + age +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                '}';
    }
}
