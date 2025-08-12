// this was the service implementation for student management.
// It will implement the methods defined in the StudentService interface.
// It will use the StudentRepo to perform CRUD operations on student data.
// It will also handle any business logic related to student management.

package com.example.service;

import com.example.entity.Student;
import com.example.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements  StudentService{

    private final StudentRepo studentRepo;

    public StudentServiceImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public Student createStudent(Student student) {
        return studentRepo.save(student);
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepo.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Optional<Student> updateStudent(Long id, Student student) {
        if (studentRepo.existsById(id)) {
            student.setId(id);
            return Optional.of(studentRepo.save(student));
        }
        return Optional.empty();
    }

    public boolean deleteStudent(Long id) {
        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
