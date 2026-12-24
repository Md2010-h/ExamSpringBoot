package com.example.Exam.Controller;


import com.example.Exam.API.ApiResponse;
import com.example.Exam.Model.Student;
import com.example.Exam.Model.Teacher;
import com.example.Exam.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping("/get")
    public ResponseEntity<?> getTeachers(){

        ArrayList<Teacher> teachers = teacherService.getTeacher();
        return ResponseEntity.status(200).body(teachers);

    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody@Valid Teacher teacher, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }


        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));
    }


    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateTeacher(@PathVariable String ID,@RequestBody@Valid Teacher teacher, Errors errors){

        boolean isUpdated = teacherService.updateTeacher(ID,teacher);

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(isUpdated==true){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String ID){

        boolean isDeleted = teacherService.deleteTeacher(ID);
        if (isDeleted == true) {
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }


    // extra end point


    @GetMapping("/get-teacher-by-id/{ID}")
    public ResponseEntity<?> getTeacherByName(@PathVariable String ID){

        Teacher teacherByName = teacherService.getTeacherByID(ID);
        return ResponseEntity.status(200).body(teacherByName);

    }




    @GetMapping("/get-teacher-by-salary/{salary}")
    public ResponseEntity<?> getTeacherBySalary(@PathVariable double salary){

        ArrayList<Teacher> teacherBySalary = teacherService.getTeacherBySalary(salary);
        return ResponseEntity.status(200).body(teacherBySalary);

    }




}
