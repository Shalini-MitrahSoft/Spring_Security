package com.example.Employee.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {

    private Long id;

    private String name;

    private String email;

    private Long departmentId;

    private Double salary;

    private LocalDate dateOfJoining;

    private String status;
}