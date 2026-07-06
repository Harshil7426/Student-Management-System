package com.harshil.studentmanagement.service;

import java.util.List;

import com.harshil.studentmanagement.model.Student;

public interface StudentService {
    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student createStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    List<Student> findByDepartment(String department);

    List<Student> searchByName(String name);
}
