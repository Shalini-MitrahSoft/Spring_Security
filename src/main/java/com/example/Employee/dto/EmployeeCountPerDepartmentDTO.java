package com.example.Employee.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeCountPerDepartmentDTO {

    private String departmentName;

    private Long employeeCount;
}