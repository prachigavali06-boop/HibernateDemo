package com.prachi.hibernate_demo.repository;

import com.prachi.hibernate_demo.entity.Student;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldFindStudentsByDepartment() {

        studentRepository.saveAll(List.of(
                new Student(901, "TestOne", "TEST_IT", 88.0),
                new Student(902, "TestTwo", "TEST_IT", 90.0),
                new Student(903, "TestThree", "Computer", 85.0)
        ));

        List<Student> students =
                studentRepository.findByDepartment("TEST_IT");

        assertEquals(2, students.size());
    }

    @Test
    void shouldReturnEmptyListForUnknownDepartment() {

        List<Student> students =
                studentRepository.findByDepartment("UNKNOWN_DEPT");

        assertTrue(students.isEmpty());
    }
}