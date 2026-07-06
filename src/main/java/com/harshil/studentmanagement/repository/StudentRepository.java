package com.harshil.studentmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harshil.studentmanagement.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByDepartmentContainingIgnoreCase(String department);

    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName,
            String lastName);
}
