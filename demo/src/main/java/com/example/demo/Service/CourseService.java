package com.example.demo.Service;

import com.example.demo.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses=new ArrayList<>();

    public ArrayList<Course> getCourses(){
        return courses;
    }
    public void addCourses(Course course){
        courses.add(course);
    }

    public boolean updateCourses(String id,Course course){
        for(int i=0;i<courses.size();i++){
            if(courses.get(i).getId().equals(id)){
                courses.set(i,course);
                return true;
            }
        }return false;
    }
    public boolean deleteCourses(String id){
        for(int i=0;i<courses.size();i++){
            if(courses.get(i).getId().equals(id)){
                courses.remove(i);
                return true;
            }
        }return false;
    }

    public ArrayList<Course> getCoursesByCategory(String category) {
        ArrayList<Course> result = new ArrayList<>();
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCategory().equalsIgnoreCase(category)) {
                result.add(courses.get(i));
            }
        }
        return result;
    }

    public boolean publishCourse(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id) && !courses.get(i).isPublished()) {
                courses.get(i).setPublished(true);
                return true;
            }
        }
        return false;
    }

    public boolean applyDiscount(String id,double percentage){
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)&&courses.get(i).getPrice()>0) {

                if (percentage>0&&percentage<=100){
                double discount =courses.get(i).getPrice()*(percentage/100);
                double newPrice=courses.get(i).getPrice()-discount;
                courses.get(i).setPrice(newPrice);
                return true;
                }
            }
        }return false;
    }

    public double calculateAveragePrice(){
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).isPublished() && courses.get(i).getPrice() > 0) {
                sum += courses.get(i).getPrice();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

}
