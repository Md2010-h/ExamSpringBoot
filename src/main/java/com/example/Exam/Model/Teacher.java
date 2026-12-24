package com.example.Exam.Model;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Valid

public class Teacher {

    @NotEmpty(message = "ID should not be empty")
    @Size(min = 2,max = 3, message = "ID length should be between 2 and 3")
    private String ID;

    @NotEmpty(message = "Name should not be empty")
    @Size(min = 3,max = 12, message = "Name length should be from 3 to 12")
    private String name;

    @NotNull(message = "Salary should not be empty")
    @Positive
    private double salary;



}
