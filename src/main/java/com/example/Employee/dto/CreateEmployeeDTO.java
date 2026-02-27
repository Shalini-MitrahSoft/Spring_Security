package com.example.Employee.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEmployeeDTO {

    private Long id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotNull
    private Long departmentId;

    @NotNull
    private Double salary;

    @NotNull
    private Date dateOfJoining;

    @NotBlank
    private String status;
}
