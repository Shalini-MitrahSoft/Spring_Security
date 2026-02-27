package com.example.Employee.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TotalSalaryPerDepartmentDTO {

    private String departmentName;

    private Double totalSalary;
}