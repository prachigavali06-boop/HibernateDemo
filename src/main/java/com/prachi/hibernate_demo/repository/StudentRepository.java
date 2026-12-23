package com.prachi.hibernate_demo.repository;

import com.prachi.hibernate_demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    @Query("SELECT s FROM Student s WHERE s.department = :dept")
    List<Student> findByDepartment(@Param("dept") String department);
}
