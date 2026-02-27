package com.example.Employee.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecentlyJoinedEmployeeDTO {

    private String employeeName;

    private Date dateOfJoining;
}