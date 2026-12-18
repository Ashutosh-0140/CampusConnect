
package com.campusconnect.backend.service;

import com.campusconnect.backend.model.Student;
import com.campusconnect.backend.repository.StudentRepository;
import com.campusconnect.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.campusconnect.backend.exception.DuplicateEmailException;
import org.springframework.security.core.context.SecurityContextHolder;
import com.campusconnect.backend.model.User;
import com.campusconnect.backend.dto.StudentProfileUpdateRequest;


@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    //private final StudentRepository studentRepository;

    // Constructor injection
    public StudentService(
            StudentRepository studentRepository,
            UserRepository userRepository) {

        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }
    // Add student
    public Student addStudent(Student student) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (studentRepository.findByUser(user).isPresent()) {
            throw new RuntimeException("Student profile already exists");
        }

        student.setUser(user);
        student.setEmail(user.getEmail());

        return studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }


    //get my profile individual
    public Student getMyProfile() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return studentRepository.findByUser(user)
                .orElseThrow(() ->
                        new RuntimeException("Student profile not found"));
    }


    // Update my own profile

    public Student updateMyProfile(StudentProfileUpdateRequest updatedStudent) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Student existingStudent = studentRepository.findByUser(user)
                .orElseThrow(() ->
                        new RuntimeException("Student profile not found"));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setCgpa(updatedStudent.getCgpa());

        return studentRepository.save(existingStudent);
    }



    //Get student by department
    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }
    //Find by cgpa
    public List<Student> getStudentsByMinimumCgpa(Double cgpa) {
        return studentRepository.findByCgpaGreaterThanEqual(cgpa);
    }

    // Update student
    public Student updateStudent(int id, Student updatedStudent) {

        Optional<Student> optionalStudent =
                studentRepository.findById(id);

        if (optionalStudent.isPresent()) {

            Student existingStudent = optionalStudent.get();

            if (!existingStudent.getEmail().equals(updatedStudent.getEmail())
                    && studentRepository.existsByEmail(updatedStudent.getEmail())) {
                throw new DuplicateEmailException("Email already registered!");
            }


            existingStudent.setName(updatedStudent.getName());
            existingStudent.setEmail(updatedStudent.getEmail());
            existingStudent.setDepartment(updatedStudent.getDepartment());
            existingStudent.setCgpa(updatedStudent.getCgpa());

            return studentRepository.save(existingStudent);
        }

        return null;
    }

    // Delete student
    public boolean deleteStudent(int id) {

        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
