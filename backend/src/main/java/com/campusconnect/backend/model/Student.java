package com.campusconnect.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import com.campusconnect.backend.model.User;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = " Department is required")
    private String department;

    @NotBlank(message = "Student name is required")
    @Size(min=2, max = 100, message="Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message="Email is required")
    @Email(message = "Please enter a valid Email address")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "CGPA is required")
    @DecimalMin(value = "0.0", message="CGPA can't be below 0")
    @DecimalMax(value="10.0", message="CGPA cannot be exceed 10" )
    private Double cgpa;

    @ManyToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    // Required by JPA and Jackson
    public Student() {
    }

    public Student(Integer id, String name, String email, String department, Double cgpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.cgpa = cgpa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
