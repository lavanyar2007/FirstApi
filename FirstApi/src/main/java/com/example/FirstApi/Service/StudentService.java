package com.example.FirstApi.Service;

import com.example.FirstApi.Component.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class StudentService {

    static List<Student>studentList=new ArrayList<>();
    static {
        studentList.add(new Student(101,"Lavi","Maths"));
        studentList.add(new Student(102,"Abi","English"));
        studentList.add(new Student(103,"Bright","Science"));
        studentList.add(new Student(104,"Jeni","Social"));
        studentList.add(new Student(105,"Karthi","Add"));

    }
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentList);
    }

    public ResponseEntity<Student> getStudent(int studentId) {
        return studentList.stream().filter(s-> s.getStudentId()==studentId).findFirst()
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<Student> addStudent(Student student) {
        studentList.add(student);
        return ResponseEntity.ok(student);
    }

    public ResponseEntity<Student> updateStudent(Student updateStudent,int studentId) {
        Student student = studentList.stream().filter(s->s.getStudentId()==studentId).findFirst().orElse(null);
        student.setStudentId(updateStudent.getStudentId());
        student.setStudentName(updateStudent.getStudentName());
        student.setCourseName(updateStudent.getCourseName());
        return ResponseEntity.ok(student);
    }

    public ResponseEntity deleteStudent(int studentId) {
        Student student = studentList.stream().filter(s->s.getStudentId()==studentId).findFirst().orElse(null);
        studentList.remove(student);
        return ResponseEntity.ok("Student removed succesfully");
    }
}
