package com.example.Employee.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEmployeeDTO {

    @NotNull
    private Long id;

    private String name;

    private String email;

    private Long departmentId;

    private Double salary;

    private String status;
}
