package com.example.Employee.service.impl;


import com.example.Employee.dto.*;
import com.example.Employee.repository.EmployeeRepository;
import com.example.Employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public String createEmployee(CreateEmployeeDTO dto) {
        repository.insertEmployee(
                dto.getName(),
                dto.getEmail(),
                dto.getDepartmentId(),
                dto.getSalary(),
                dto.getDateOfJoining(),
                dto.getStatus()
        );
        return "Employee inserted successfully";
    }


    @Override
    public String updateEmployee(Long id,UpdateEmployeeDTO dto) {
        repository.updateEmployee(
                id,
                dto.getName(),
                dto.getEmail(),
                dto.getDepartmentId(),
                dto.getSalary(),
                dto.getStatus());
        return "Employee updated successfully";
    }

    @Override
    public String deleteEmployee(Long id) {
    repository.deleteEmployee(id);
    return "Employee deleted successfully";
    }

    @Override
    public List<CreateEmployeeDTO> getAllEmployees() {
        return repository.getAllEmployees();
    }

    @Override
    public CreateEmployeeDTO getEmployeeById(Long id) {
        return repository.getEmployeeById(id);
    }

    @Override
    public List<EmployeeWithDepartmentDTO> getEmployeesWithDepartment() {
        return repository.getEmployeesWithDepartment();
    }

    @Override
    public List<EmployeeByProjectDTO> getEmployeesByProject(Long projectId) {
        return repository.getEmployeesByProject(projectId);
    }

    @Override
    public List<EmployeeWithoutProjectDTO> getEmployeesWithoutProject() {
        return repository.getEmployeesWithoutProject();
    }

    @Override
    public List<ProjectWiseEmployeeDTO> getProjectWiseEmployees() {
        return repository.getProjectWiseEmployees();
    }

    @Override
    public List<TopHighestPaidEmployeeDTO> getTopHighestPaidEmployees() {
        return repository.getTopHighestPaidEmployees();
    }

    @Override
    public List<RecentlyJoinedEmployeeDTO> getRecentlyJoinedEmployees(int months) {
        return repository.getRecentlyJoinedEmployees(months);
    }

//    @Override
//    public List<Object[]> searchEmployees(SearchEmployeeDTO dto) {
//        return repository.searchEmployees(dto);
//    }
    @Override
    public List<Object[]> searchEmployees(SearchEmployeeDTO dto) {
        return repository.searchEmployees(
            dto.getName(),
            dto.getDepartmentName(),
            dto.getMinSalary(),
            dto.getMaxSalary());
}

    @Override
    public List<MultiProjectEmployeeDTO> getMultiProjectEmployees() {
        return repository.getMultiProjectEmployees();
    }

    @Override
    public List<AboveAverageSalaryEmployeeDTO> getAboveAverageSalaryEmployees() {
        return repository.getAboveAverageSalaryEmployees();
    }

    @Override
    public List<LongestServingEmployeeDTO> getLongestServingEmployees() {
        return repository.getLongestServingEmployees();
    }
}