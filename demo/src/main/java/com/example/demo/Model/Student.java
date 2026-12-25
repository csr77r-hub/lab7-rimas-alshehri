package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Student {

    private ArrayList<String> enrolledCourses=new ArrayList<>();
    private ArrayList<String> attendedCourses=new ArrayList<>();

    @NotEmpty(message = "Id should not be empty.")
    @Pattern(regexp = "S[0-9]{3}",message = "ID should be start S and 3 number like S100")
    private String id;

    @NotEmpty(message = "Name should not be empty.")
    @Size(min = 3,max = 10,message = "Name should be between 3 and 10 characters")
    private String name;

    @NotEmpty(message = "Email should not be empty.")
    @Email(message = "Invalid email")
    private String email;

    @NotNull(message = "Age should be not empty")
    @Min(value = 18,message = "Age should be at least 18")
    private int age;

    private boolean active;

}
