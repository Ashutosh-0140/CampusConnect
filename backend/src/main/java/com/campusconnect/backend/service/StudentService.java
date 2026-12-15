
package com.campusconnect.backend.service;

import com.campusconnect.backend.model.Student;
import com.campusconnect.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.campusconnect.backend.exception.DuplicateEmailException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add student
    public Student addStudent(Student student) {
        if(studentRepository.existsByEmail(student.getEmail())){
            throw new DuplicateEmailException("Email Already registered");
        }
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
