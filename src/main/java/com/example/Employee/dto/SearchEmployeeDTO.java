package com.example.Employee.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchEmployeeDTO {

    private long id;

    private String name;

    private String email;

    private Integer departmentId;

    private String departmentName;

    private Double minSalary;

    private Double maxSalary;

    private String status;


}