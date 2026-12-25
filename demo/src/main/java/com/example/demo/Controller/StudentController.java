package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudent() {
        ArrayList<Student> result = studentService.getStudents();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student,Errors errors) {
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean updateStd = studentService.updateStudent(id, student);
        if (updateStd) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        boolean deleteStd = studentService.deleteStudent(id);
        if (deleteStd) {
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @PutMapping("/enrollCourse/{studentId}/{courseId}")
    public ResponseEntity<?> enrollCourse(@PathVariable String studentId,@PathVariable String courseId){
        boolean result=studentService.enrollCourse(studentId,courseId);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Course enrolled"));
        }return ResponseEntity.status(400).body(new ApiResponse("Unable to register for the course"));
    }

    @PutMapping("/attendCourse/{studentId}/{courseId}")
    public ResponseEntity<?> attendCourse(@PathVariable String studentId,@PathVariable String courseId){
        boolean result=studentService.attendCourse(studentId,courseId);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Attendance recorded"));
        }return ResponseEntity.status(400).body(new ApiResponse("Unable to record attendance"));
    }
}
