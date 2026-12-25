package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Assignment;
import com.example.demo.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAssignment(){
        ArrayList<Assignment> result=assignmentService.getAssignments();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignments(@RequestBody @Valid Assignment assignment, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        assignmentService.addAssignment(assignment);
        return ResponseEntity.status(200).body(new ApiResponse("Assignments added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id,@RequestBody @Valid Assignment assignment,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updateAs=assignmentService.updateAssignment(id,assignment);
        if(updateAs){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated"));
        }return ResponseEntity.status(400).body(new ApiResponse("Not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id){
        boolean deleteAs=assignmentService.deleteAssignment(id);
        if(deleteAs){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted"));
        }return ResponseEntity.status(400).body(new ApiResponse("Not found"));
    }

    @GetMapping("/getAssignmentByCourseId/{courseId}")
    public ResponseEntity<?> getAssignmentByCourseId(@PathVariable String courseId){
        ArrayList<Assignment> result=assignmentService.getAssignmentByCourseId(courseId);

        if(!result.isEmpty()){
            return ResponseEntity.status(200).body(result);
        }return ResponseEntity.status(400).body(new ApiResponse("No assignments found for this course"));
    }

    @GetMapping("/calculateTotalMark/{courseId}")
    public ResponseEntity<?> calculateTotalMark(@PathVariable String courseId){
        int result=assignmentService.calculateTotalMark(courseId);

        if(result>0){
            return ResponseEntity.status(200).body(result);
        }return ResponseEntity.status(400).body(new ApiResponse("No assignments found for this course"));
    }

    @PutMapping("/extendDeadline/{id}/{days}")
    public ResponseEntity<?> extendDeadline(@PathVariable String id,@PathVariable int days){
        boolean result=assignmentService.extendDeadline(id,days);

        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deadline extended"));
        }return ResponseEntity.status(400).body(new ApiResponse("Invalid number of days or Not found assignment"));
    }

    @PutMapping("/updateAssignmentTotalMark/{id}/{mark}")
    public ResponseEntity<?> updateAssignmentTotalMark(@PathVariable String id,@PathVariable int mark){
        boolean result=assignmentService.updateAssignmentTotalMark(id, mark);

        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Total mark updated"));
        }return ResponseEntity.status(400).body(new ApiResponse("Invalid mark or Mark same mark or Not found assignment"));

    }

}
