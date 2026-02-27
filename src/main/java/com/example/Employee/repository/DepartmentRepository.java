package com.example.Employee.repository;


import com.example.Employee.dto.*;
import com.example.Employee.entity.Department;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO departments (department_id, department_name, location) " +
        "VALUES (:department_id, :department_name, :location)",
        nativeQuery = true)
    void insertDepartment(
        @Param("department_id") Long departmentId,
        @Param("department_name") String departmentName,
        @Param("location") String location);


    @Modifying
    @Transactional
    @Query(value = "UPDATE departments SET department_name = :department_name, location = :location WHERE department_id = :department_id", nativeQuery = true)
    void updateDepartment(@Param("department_id") Long department_id, @Param("department_name") String department_name, @Param("location") String location);


    @Modifying
    @Query(value = "DELETE FROM Department d WHERE d.id = :department_id", nativeQuery = true)
    void deleteDepartment(@Param("department_id") Long departmentId);


    @Query(value = "SELECT d.department_name AS departmentName, COUNT(e.id) AS employeeCount " +
                    "FROM departments d " +
                    "LEFT JOIN employees e ON d.department_id = e.department_id " +
                    "GROUP BY d.department_name",
            nativeQuery = true
    )
    List<EmployeeCountPerDepartmentDTO> getEmployeeCountPerDepartment();

    @Query(value = "SELECT d.department_name AS departmentName, SUM(e.salary) AS totalSalary " +
                "FROM departments d " +
                "JOIN employees e ON d.department_id = e.department_id " +
                "GROUP BY d.department_name",
        nativeQuery = true)
     List<TotalSalaryPerDepartmentDTO> getTotalSalaryPerDepartment();

    @Query(value = "SELECT d.department_name AS departmentName,e.status AS status, COUNT(e.id) AS count" +
        "FROM employees e" +
        "JOIN departments d ON e.department_id = d.department_id" +
        "GROUP BY d.department_name, e.status", nativeQuery = true)
    List<DepartmentStatusCountDTO> getDepartmentStatusCount();


    @Query(value = "SELECT d.department_name AS departmentName " +
            "FROM departments d" +
        "LEFT JOIN employees e ON d.department_id = e.department_id" +
        "WHERE e.id IS NULL", nativeQuery = true)
    List<DepartmentWithoutEmployeeDTO> getDepartmentsWithoutEmployee();
}