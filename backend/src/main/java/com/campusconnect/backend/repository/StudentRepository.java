
package com.campusconnect.backend.repository;

import com.campusconnect.backend.model.Student;
import com.campusconnect.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {
    boolean existsByEmail(String email);
    List<Student> findByDepartment(String department);
    List<Student> findByCgpaGreaterThanEqual(Double cgpa);
    Optional<Student> findByUser(User user);
}
