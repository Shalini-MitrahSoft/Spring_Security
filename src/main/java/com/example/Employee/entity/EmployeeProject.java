package com.example.Employee.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee_projects")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeProject {

    @Id
    @Column(name = "employee_id")
    private Long employeeId;

    @Id
    @Column(name = "project_id")
    private Long projectId;
}