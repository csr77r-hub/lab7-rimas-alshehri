package com.example.demo.Service;

import com.example.demo.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public boolean updateStudent(String id, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean enrollCourse(String studentId,String courseId){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId().equals(studentId) && students.get(i).isActive()){
                if(!students.get(i).getEnrolledCourses().contains(courseId)){
                    students.get(i).getEnrolledCourses().add(courseId);
                    return true;
                }
            }
        }return false;
    }

    public boolean attendCourse(String studentId, String courseId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(studentId) && students.get(i).isActive()) {
                if (students.get(i).getEnrolledCourses().contains(courseId) && !students.get(i).getAttendedCourses().contains(courseId)) {
                    students.get(i).getAttendedCourses().add(courseId);
                    return true;
                }
            }
        }
        return false;
    }

}
