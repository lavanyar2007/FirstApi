package com.example.FirstApi.Component;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private int studentId;
    private String studentName;
    private String courseName;

    public Student() {
    }

    public Student(int studentId, String studentName, String courseName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseName = courseName;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
