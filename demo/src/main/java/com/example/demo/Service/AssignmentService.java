package com.example.demo.Service;

import com.example.demo.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {

    ArrayList<Assignment> assignments=new ArrayList<>();

    public ArrayList<Assignment> getAssignments(){
        return assignments;
    }

    public void addAssignment(Assignment assignment){
        assignments.add(assignment);
    }

    public boolean updateAssignment(String id,Assignment assignment){
        for(int i=0;i<assignments.size();i++){
            if(assignments.get(i).getId().equals(id)){
                assignments.set(i,assignment);
                return true;
            }
        }return false;
    }

    public boolean deleteAssignment(String id){
        for(int i=0;i<assignments.size();i++){
            if(assignments.get(i).getId().equals(id)){
                assignments.remove(i);
                return true;
            }
        }return false;
    }

    public ArrayList<Assignment> getAssignmentByCourseId(String courseId){
        ArrayList<Assignment> result=new ArrayList<>();

        for(int i=0;i<assignments.size();i++){
            if(assignments.get(i).getCourseId().equals(courseId)){
                result.add(assignments.get(i));
            }
        }return result;
    }

    public int calculateTotalMark(String courseId){
        int sum=0;
        for (int i=0;i<assignments.size();i++){
            if(assignments.get(i).getCourseId().equals(courseId)){
            sum+=assignments.get(i).getTotalMark();
            }
        }return sum;
    }

    public boolean extendDeadline(String id,int days){
        for (int i=0;i<assignments.size();i++){
            if(assignments.get(i).getId().equals(id) && days > 0){
                LocalDate newDate=assignments.get(i).getDueDate().plusDays(days);
                assignments.get(i).setDueDate(newDate);
                return true;
            }
        }return false;
    }

    public boolean updateAssignmentTotalMark(String id, int mark) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                if (mark >= 5 && mark <= 100 && assignments.get(i).getTotalMark() != mark) {
                    assignments.get(i).setTotalMark(mark);
                    return true;
                }
            }
        }
        return false;
    }

}
