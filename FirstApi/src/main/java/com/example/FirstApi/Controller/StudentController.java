package com.example.FirstApi.Controller;

import com.example.FirstApi.Component.Student;
import com.example.FirstApi.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> GetAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> GetStudent(@PathVariable("id") int studentId){
        return studentService.getStudent(studentId);
    }

    @PostMapping("/create")
    public ResponseEntity<Student> AddStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> UpdateStudent(@RequestBody Student student ,
                                                 @PathVariable("id") int studentId){
       return studentService.updateStudent(student,studentId);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity DeleteStudent(@PathVariable("id") int studentId){
        return studentService.deleteStudent(studentId);
    }
}
