package com.example.Exam.Service;


import com.example.Exam.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

            ArrayList<Student> students = new ArrayList<>();


            public ArrayList<Student> getStudents(){
                return students;
            }


            public void addStudent(Student student){

                students.add(student);

            }

            public boolean updateStudent(String ID, Student student){
                boolean isUpdated;
                for (int i=0; i<students.size();i++){
                    if (students.get(i).getID().equalsIgnoreCase(ID)){
                        students.set(i,student);
                        return isUpdated=true;
                    }
                }

                return isUpdated=false;
            }

            public boolean deleteStudent(String ID){
                boolean isDeleted;
                for (int i=0; i<students.size();i++){
                    if(students.get(i).getID().equalsIgnoreCase(ID)){
                        students.remove(i);
                        return isDeleted =true;
                    }
                }
                return isDeleted =false;
            }


            // extra end point




            public Student getStudentByName(String name){
                for (int i=0; i<students.size();i++){
                    if (students.get(i).getName().equalsIgnoreCase(name)){
                        return students.get(i);
                    }
                }
                return null;
            }


            public ArrayList<Student> getStudentByMajor(String major){
                ArrayList<Student> studentByMajor = new ArrayList<>();

                for (int i=0; i<students.size();i++){
                    if (students.get(i).getMajor().equalsIgnoreCase(major)){
                        studentByMajor.add(students.get(i));
                    }
                }

                return studentByMajor;

            }





} // end service
