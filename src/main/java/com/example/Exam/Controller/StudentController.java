package com.example.Exam.Controller;


import com.example.Exam.API.ApiResponse;
import com.example.Exam.Model.Student;
import com.example.Exam.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService;

            @GetMapping("/get")
            public ResponseEntity<?> getStudents(){

                ArrayList<Student> students = studentService.getStudents();
                return ResponseEntity.status(200).body(students);

            }

            @PostMapping("/add")

            public ResponseEntity<?> addStudent(@Valid@RequestBody Student student, Errors errors){
                if (errors.hasErrors()){
                    String message = errors.getFieldError().getDefaultMessage();
                    return ResponseEntity.status(400).body(message);
                }


                studentService.addStudent(student);

                return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
            }


            @PutMapping("/update/{ID}")

            public ResponseEntity<?> updateStudent(@Valid@RequestBody Student student,@PathVariable String ID, Errors errors){

                boolean isUpdated = studentService.updateStudent(ID,student);

                if(errors.hasErrors()){
                    String message = errors.getFieldError().getDefaultMessage();
                    return ResponseEntity.status(400).body(message);
                }

                if(isUpdated==true){
                    return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
                }
                return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
            }

            @DeleteMapping("/delete/{ID}")
            public ResponseEntity<?> deleteStudent(@PathVariable String ID){

                boolean isDeleted = studentService.deleteStudent(ID);
                if (isDeleted == true) {
                    return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
                }
                return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
            }


            // extra end point

            @GetMapping("/get-student-by-name/{name}")
            public ResponseEntity<?> getStudentByName(@PathVariable String name){

                Student student2 = studentService.getStudentByName(name);
                return ResponseEntity.status(200).body(student2);

            }

            @GetMapping("/get-student-by-major/{major}")
            public ResponseEntity<?> getStudentByMajor(@PathVariable String major){

                ArrayList<Student> studentByMajor = studentService.getStudentByMajor(major);
                return ResponseEntity.status(200).body(studentByMajor);


            }






}
