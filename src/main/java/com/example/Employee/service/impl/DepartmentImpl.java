package com.example.Employee.service.impl;


import com.example.Employee.dto.*;
import com.example.Employee.repository.DepartmentRepository;
import com.example.Employee.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import org.apache.catalina.webresources.CachedResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    @Override
    public String createDepartment(CreateDepartmentDTO dto) {
        repository.insertDepartment(
                dto.getDepartmentId(),
                dto.getDepartmentName(),
                dto.getLocation());

        return "Department inserted successfully";
    }

    @Override
    public String updateDepartment(Long departmentId, CreateDepartmentDTO createDepartmentDTO) {
        repository.updateDepartment(
                createDepartmentDTO.getDepartmentId(),
                createDepartmentDTO.getDepartmentName(),
                createDepartmentDTO.getDepartmentName());
        return "Department updated successfully";
    }

    @Override
    public void deleteDepartment(Long departmentId) {
        repository.deleteDepartment(departmentId);
    }

    @Override
    public List<EmployeeCountPerDepartmentDTO> getEmployeeCountPerDepartment() {
        return repository.getEmployeeCountPerDepartment();
    }

    @Override
    public List<TotalSalaryPerDepartmentDTO> getTotalSalaryPerDepartment() {
        return repository.getTotalSalaryPerDepartment();
    }

    @Override
    public List<DepartmentStatusCountDTO> getDepartmentStatusCount() {
        return repository.getDepartmentStatusCount();
    }

    @Override
    public List<DepartmentWithoutEmployeeDTO> getDepartmentsWithoutEmployee() {
        return repository.getDepartmentsWithoutEmployee();
    }
}