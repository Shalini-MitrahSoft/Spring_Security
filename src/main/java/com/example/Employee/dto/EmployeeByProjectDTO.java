package com.example.Employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeByProjectDTO {

    private Long employeeId;

    private String employeeName;

    private String projectName;
}
