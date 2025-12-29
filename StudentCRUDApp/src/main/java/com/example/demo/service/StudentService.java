package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student updateStudent(Long id, Student newStudent) {
        return repository.findById(id).map(student -> {
            student.setName(newStudent.getName());
            student.setCourse(newStudent.getCourse());
            return repository.save(student);
        }).orElseThrow();
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
