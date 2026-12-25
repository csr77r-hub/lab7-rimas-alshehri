package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Course;
import com.example.demo.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

   private final CourseService courseService;

   @GetMapping("/get")
   public ResponseEntity<?> getCourses(){
      ArrayList<Course> result=courseService.getCourses();
      return ResponseEntity.status(200).body(result);
   }

   @PostMapping("/add")
   public ResponseEntity<?> addCourses(@RequestBody @Valid Course course, Errors errors){
      if(errors.hasErrors()){
         String message=errors.getFieldError().getDefaultMessage();
         return ResponseEntity.status(400).body(message);
      }
      courseService.addCourses(course);
      return ResponseEntity.status(200).body(new ApiResponse("Courses added"));
   }

   @PutMapping("/update/{id}")
   public ResponseEntity<?> updateCourses(@PathVariable String id, @RequestBody @Valid Course course, Errors errors){
      if(errors.hasErrors()){
         String message=errors.getFieldError().getDefaultMessage();
         return ResponseEntity.status(400).body(message);
      }
      boolean updateAs=courseService.updateCourses(id,course);
      if(updateAs){
         return ResponseEntity.status(200).body(new ApiResponse("Courses updated"));
      }return ResponseEntity.status(400).body(new ApiResponse("Not found"));
   }

   @DeleteMapping("/delete/{id}")
   public ResponseEntity<?> deleteCourses(@PathVariable String id){
      boolean deleteAs=courseService.deleteCourses(id);
      if(deleteAs){
         return ResponseEntity.status(200).body(new ApiResponse("Courses deleted"));
      }return ResponseEntity.status(400).body(new ApiResponse("Not found"));
   }

   @GetMapping("/getCoursesByCategory/{category}")
   public ResponseEntity<?> getCoursesByCategory(@PathVariable String category){
      ArrayList<Course> result=courseService.getCoursesByCategory(category);
      if(!result.isEmpty()){
         return ResponseEntity.status(200).body(result);
      }return ResponseEntity.status(400).body(new ApiResponse("No course found in this category"));
   }

   @PutMapping("/publishCourse/{id}")
   public ResponseEntity<?> publishCourse(@PathVariable String id){
      boolean result=courseService.publishCourse(id);
      if(result){
         return ResponseEntity.status(200).body(new ApiResponse("Course Published"));
      }return ResponseEntity.status(400).body(new ApiResponse("The course is already published or not found"));
   }

   @PutMapping("/applyDiscount/{id}/{percentage}")
   public ResponseEntity<?> applyDiscount(@PathVariable String id,@PathVariable double percentage){
      boolean result=courseService.applyDiscount(id, percentage);
      if(result){
         return ResponseEntity.status(200).body(new ApiResponse("The discount has been applied to this course"));
      }return ResponseEntity.status(400).body(new ApiResponse("This course isn't included in the discount or course not found or course is free"));
   }

   @GetMapping("/calculateAveragePrice")
   public ResponseEntity<?> calculateAveragePrice(){
      double result=courseService.calculateAveragePrice();

      if(result>0){
         return ResponseEntity.status(200).body(result);
      }return ResponseEntity.status(400).body(new ApiResponse("No paid and published course found"));
   }
}
