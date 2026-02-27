package com.example.Employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentStatusCountDTO {

    private String departmentName;

    private String status;

    private Long count;
}
