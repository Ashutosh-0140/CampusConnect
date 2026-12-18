package com.campusconnect.backend.controller;

import com.campusconnect.backend.model.Student;
import com.campusconnect.backend.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.campusconnect.backend.dto.StudentProfileUpdateRequest;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student){
        Student savedStudent = studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById
            (@PathVariable int id){
        Student student = studentService.getStudentById(id);

        if(student == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping("/department/{department}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Student>> getStudentsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                studentService.getStudentsByDepartment(department)
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/cgpa/{cgpa}")
    public ResponseEntity<List<Student>> getStudentsByMinimumCgpa(
            @PathVariable Double cgpa) {

        return ResponseEntity.ok(
                studentService.getStudentsByMinimumCgpa(cgpa)
        );
    }

    @GetMapping("/me")
    public ResponseEntity<Student> getMyProfile() {
        return ResponseEntity.ok(studentService.getMyProfile());
    }




    @PutMapping("/me")
    public ResponseEntity<Student> updateMyProfile(
            @Valid @RequestBody StudentProfileUpdateRequest updatedStudent) {

        Student student = studentService.updateMyProfile(updatedStudent);

        return ResponseEntity.ok(student);
    }



    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @Valid @RequestBody Student updateStudent
    ){
        Student student = studentService.updateStudent(id, updateStudent);

        if(student == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id){
        boolean deleted = studentService.deleteStudent(id);

        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
