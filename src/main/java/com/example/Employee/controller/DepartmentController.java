package com.example.Employee.controller;


import com.example.Employee.dto.*;
import com.example.Employee.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping("/create")
    public String createDepartment(@RequestBody CreateDepartmentDTO dto) {
        return service.createDepartment(dto);
    }

    @PutMapping("/update/{id}")
    public String updateDepartment(@PathVariable ("id") Long departmentId, CreateDepartmentDTO dto) {
        return service.updateDepartment(departmentId, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long departmentId) {
        service.deleteDepartment(departmentId);
    }


    @GetMapping("/employee-count")
    public List<EmployeeCountPerDepartmentDTO> getEmployeeCountPerDepartment() {
        return service.getEmployeeCountPerDepartment();
    }

    @GetMapping("/total-salary")
    public List<TotalSalaryPerDepartmentDTO> getTotalSalaryPerDepartment() {
        return service.getTotalSalaryPerDepartment();
    }

    @GetMapping("/status-count")
    public List<DepartmentStatusCountDTO> getDepartmentStatusCount() {
        return service.getDepartmentStatusCount();
    }

    @GetMapping("/without-employee")
    public List<DepartmentWithoutEmployeeDTO> getDepartmentsWithoutEmployee() {
        return service.getDepartmentsWithoutEmployee();
    }
}