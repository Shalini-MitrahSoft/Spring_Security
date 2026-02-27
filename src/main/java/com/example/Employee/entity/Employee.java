package com.example.Employee.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Column(name = "department_id")
    private Long departmentId;

    private Double salary;

    @Column(name = "date_of_joining")
    private LocalDate dateOfJoining;

    private String status;
}