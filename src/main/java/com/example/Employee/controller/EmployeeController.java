package com.example.Employee.controller;


import com.example.Employee.dto.*;
import com.example.Employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
@RequiredArgsConstructor
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/create")
    public String createEmployee(@RequestBody CreateEmployeeDTO dto) {
       return service.createEmployee(dto);
    }

    @PutMapping("/update/{id}")
    public String updateEmployee(@PathVariable Long id,@RequestBody UpdateEmployeeDTO dto) {
       return service.updateEmployee(id,dto);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return service.deleteEmployee(id);
    }

    @GetMapping("/getAll")
    public List<CreateEmployeeDTO> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public CreateEmployeeDTO getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    @GetMapping("/with-department")
    public List<EmployeeWithDepartmentDTO> getEmployeesWithDepartment() {
        return service.getEmployeesWithDepartment();
    }

    @GetMapping("/project-wise")
    public List<ProjectWiseEmployeeDTO> getProjectWiseEmployees() {
        return service.getProjectWiseEmployees();
    }

    @GetMapping("/without-project")
    public List<EmployeeWithoutProjectDTO> getEmployeesWithoutProject() {
        return service.getEmployeesWithoutProject();
    }

    @GetMapping("/by-project/{projectId}")
    public List<EmployeeByProjectDTO> getEmployeesByProject(@PathVariable Long projectId) {
        return service.getEmployeesByProject(projectId);
    }

    @GetMapping("/top-paid")
    public List<TopHighestPaidEmployeeDTO> getTopHighestPaidEmployees() {
        return service.getTopHighestPaidEmployees();
    }

    @GetMapping("/recently-joined/{months}")
    public List<RecentlyJoinedEmployeeDTO> getRecentlyJoinedEmployees(
            @PathVariable int months) {
        return service.getRecentlyJoinedEmployees(months);
    }

    @GetMapping("/search")
    public List<Object[]> searchEmployees(SearchEmployeeDTO search) {

        return service.searchEmployees(search);
    }

    @GetMapping("/multi-project")
    public List<MultiProjectEmployeeDTO> getMultiProjectEmployees() {
        return service.getMultiProjectEmployees();
    }

    @GetMapping("/above-average-salary")
    public List<AboveAverageSalaryEmployeeDTO> getAboveAverageSalaryEmployees() {
        return service.getAboveAverageSalaryEmployees();
    }

    @GetMapping("/longest-serving")
    public List<LongestServingEmployeeDTO> getLongestServingEmployees() {
        return service.getLongestServingEmployees();
    }
}