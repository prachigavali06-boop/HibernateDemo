package com.prachi.hibernate_demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="students")
public class Student {
    @Id
    private int id;

    @NotBlank(message = "Student name is required")
    @Column(name = "name")
    private String name;

    @NotBlank(message = "Department is required")
    @Column(name = "department")
    private String department;

    @DecimalMin(value = "0.0", message = "Percentage cannot be below 0")
    @DecimalMax(value = "100.0", message = "Percentage cannot exceed 100")
    @Column(name = "percentage")
    private double percentage;
    public Student(){}

    public Student(int id, String name, String department, double percentage) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.percentage = percentage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}
