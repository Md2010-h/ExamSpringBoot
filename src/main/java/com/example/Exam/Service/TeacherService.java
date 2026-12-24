package com.example.Exam.Service;


import com.example.Exam.Model.Student;
import com.example.Exam.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {


    ArrayList<Teacher> teachers = new ArrayList<>();


    public ArrayList<Teacher> getTeacher(){
        return teachers;
    }


    public void addTeacher(Teacher teacher){

        teachers.add(teacher);

    }

    public boolean updateTeacher(String ID, Teacher teacher){
        boolean isUpdated;
        for (int i=0; i<teachers.size();i++){
            if (teachers.get(i).getID().equalsIgnoreCase(ID)){
                teachers.set(i,teacher);
                return isUpdated=true;
            }
        }

        return isUpdated=false;
    }

    public boolean deleteTeacher(String ID){
        boolean isDeleted;
        for (int i=0; i<teachers.size();i++){
            if(teachers.get(i).getID().equalsIgnoreCase(ID)){
                teachers.remove(i);
                return isDeleted =true;
            }
        }
        return isDeleted =false;
    }

    // extra end point


        public Teacher getTeacherByID(String ID){
            for (int i=0; i<teachers.size();i++){
                if(teachers.get(i).getID().equalsIgnoreCase(ID)){
                    return teachers.get(i);
                }
            }
            return null;
        }


        public ArrayList<Teacher> getTeacherBySalary(double salary){
           ArrayList<Teacher> teacherBySalary = new ArrayList<>();

            for (int i=0; i<teachers.size();i++){
                if (teachers.get(i).getSalary() >= salary){
                    teacherBySalary.add(teachers.get(i));
                }
            }
            return teacherBySalary;
        }




}// end service
