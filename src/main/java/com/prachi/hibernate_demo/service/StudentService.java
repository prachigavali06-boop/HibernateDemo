package com.prachi.hibernate_demo.service;

import com.prachi.hibernate_demo.entity.Student;
import com.prachi.hibernate_demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public void performOperations() {

        // CREATE
        Student student = new Student(
                104, "Amit", "IT", 88.05
        );

        studentRepository.save(student);

        // READ ALL
        List<Student> students =
                studentRepository.findAll();

        // READ BY ID
        Optional<Student> result =
                studentRepository.findById(101);

        // DELETE
        studentRepository.deleteById(104);
    }

    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
}
