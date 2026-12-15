
package com.campusconnect.backend.repository;

import com.campusconnect.backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

}
