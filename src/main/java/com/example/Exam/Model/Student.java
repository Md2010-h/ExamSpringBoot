package com.example.Exam.Model;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Valid
public class Student {

        @NotEmpty(message = "ID should not be empty")
        @Size(min = 2,max = 3, message = "ID length should be between 2 and 3")
        private String ID;

        @NotEmpty(message = "Name should not be empty")
        @Size(min = 3,max = 12, message = "Name length should be from 3 to 12")
        private String name;

        @NotNull(message = "Age should not be null")
        @Min(value = 6,message = "age should be at least 6")
        private int age;

        @NotEmpty(message = "Major should not be empty")
        private String major;


}
