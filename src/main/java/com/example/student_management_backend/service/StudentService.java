package com.example.student_management_backend.service;

import com.example.student_management_backend.entity.Student;
import com.example.student_management_backend.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add Student
    public Student addStudent(Student student) {
        student.setId(null);
        return repository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with ID: " + id
                    )
                );
    }

    // Update Student
    public Student updateStudent(Long id, Student details) {

        Student student = getStudentById(id);

        student.setFullName(details.getFullName());
        student.setEmail(details.getEmail());
        student.setCourse(details.getCourse());
        student.setAge(details.getAge());

        return repository.save(student);
    }

    // Delete Student
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        repository.delete(student);
    }
}