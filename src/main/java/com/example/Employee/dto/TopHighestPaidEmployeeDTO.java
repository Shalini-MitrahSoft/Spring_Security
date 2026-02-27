package com.example.Employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TopHighestPaidEmployeeDTO {

    private String employeeName;

    private Double salary;

    private String departmentName;
}
