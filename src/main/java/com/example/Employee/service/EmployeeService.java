package com.example.Employee.service;

import com.example.Employee.dto.*;

import java.util.List;

public interface EmployeeService {

    String createEmployee(CreateEmployeeDTO dto);

    String updateEmployee(Long id,UpdateEmployeeDTO dto);

    String deleteEmployee(Long id);

    List<CreateEmployeeDTO> getAllEmployees();

    CreateEmployeeDTO getEmployeeById(Long id);


    List<EmployeeWithDepartmentDTO> getEmployeesWithDepartment();

    List<EmployeeByProjectDTO> getEmployeesByProject(Long projectId);

    List<EmployeeWithoutProjectDTO> getEmployeesWithoutProject();

    List<ProjectWiseEmployeeDTO> getProjectWiseEmployees();

    List<TopHighestPaidEmployeeDTO> getTopHighestPaidEmployees();

    List<RecentlyJoinedEmployeeDTO> getRecentlyJoinedEmployees(int months);

    List<Object[]> searchEmployees(SearchEmployeeDTO dto);

    List<MultiProjectEmployeeDTO> getMultiProjectEmployees();

    List<AboveAverageSalaryEmployeeDTO> getAboveAverageSalaryEmployees();

    List<LongestServingEmployeeDTO> getLongestServingEmployees();
}