package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Id should be not empty")
    @Pattern(regexp = "C[0-9]{3}",message = "ID should be start with C and 3 number like C100")
    private String id;

    @NotEmpty(message = "Title should be not empty")
    @Size(min = 5,max = 50,message = "Title should be between 5 and 50 characters")
    private String title;

    @NotEmpty(message = "Category should be not empty")
    @Pattern(regexp = "Programming|Design|Business|Data Science",message = "Category should be Programming, Design, Business or Data Science")
    private String category;

    @PositiveOrZero(message = "Price should be positive or zero")
    @Max(value = 5000,message = "Price Should be not more than 5000")
    private double price;

    private boolean published;

}
