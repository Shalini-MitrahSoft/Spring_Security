package com.example.Employee.service;



import com.example.Employee.dto.*;

import java.util.List;

public interface DepartmentService {

    String createDepartment(CreateDepartmentDTO createDepartmentDTO);

    String updateDepartment(Long departmentId, CreateDepartmentDTO createDepartmentDTO);

    void deleteDepartment(Long departmentId);

    List<EmployeeCountPerDepartmentDTO> getEmployeeCountPerDepartment();

    List<TotalSalaryPerDepartmentDTO> getTotalSalaryPerDepartment();

    List<DepartmentStatusCountDTO> getDepartmentStatusCount();

    List<DepartmentWithoutEmployeeDTO> getDepartmentsWithoutEmployee();
}