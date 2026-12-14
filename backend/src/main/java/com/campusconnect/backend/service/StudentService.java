package com.campusconnect.backend.service;

import com.campusconnect.backend.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public Student addStudent(Student student){
        students.add(student);
        return student;
    }
    public List<Student> getAllStudents(){
        return students;
    }
    public Student getStudentById(int id){
        for(Student student: students){
            if(student.getId() == id){
                return student;
            }
        }
        return null;
    }

    public Student updateStudent(int id, Student updatedStudent){
        for(Student student: students){
            if(student.getId() == id){
                student.setName(updatedStudent.getName());
                student.setEmail(updatedStudent.getEmail());
                student.setDepartment(updatedStudent.getDepartment());
                student.setCgpa(updatedStudent.getCgpa());
                return student;
            }
        }
        return null;
    }
    public boolean deleteStudent(int id){
        return students.removeIf(student -> student.getId() ==  id);
    }

}
