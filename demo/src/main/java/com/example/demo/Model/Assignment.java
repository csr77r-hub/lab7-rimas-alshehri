package com.example.demo.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "Id should be not empty")
    @Pattern(regexp = "A[0-9]{3}",message = "ID should be start A and max 3 number like A100")
    private String id;

    @NotEmpty(message = "Id should be not empty")
    @Pattern(regexp = "C[0-9]{3}",message = "ID should be start C and max 3 number like C100")
    private String courseId;

    @NotEmpty(message = "Title should be not empty")
    @Size(min = 5,max = 50,message = "Title should be between 5 and 50 characters")
    private String title;

    @Min(value = 5,message = "Minimum mark is 5")
    @Max(value = 100,message = "Maximum mark is 100")
    private int totalMark;

    @NotNull(message = "Due Date should be not null")
    @FutureOrPresent(message = "Due Date should be future or present")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

}
