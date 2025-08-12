// this was the student service interface
// it will be used to define the methods for managing student data

package com.example.service;

import com.example.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student createStudent(Student student);

    Optional<Student> getStudentById(Long id);

    List<Student> getAllStudents();

    Optional<Student> updateStudent(Long id, Student student);

    boolean deleteStudent(Long id);
}
