package com.example.Employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CreateDepartmentDTO {

    private Long departmentId;

    private String departmentName;

    private String location;
}
