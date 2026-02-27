package com.example.Employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AboveAverageSalaryEmployeeDTO {

    private String employeeName;

    private String departmentName;

    private Double salary;
}