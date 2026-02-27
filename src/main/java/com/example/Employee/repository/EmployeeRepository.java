package com.example.Employee.repository;


import com.example.Employee.dto.*;
import com.example.Employee.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO employees (name, email, department_id, salary, date_of_joining, status) " +
        "VALUES (:name, :email, :departmentId, :salary, :dateOfJoining, :status)",
        nativeQuery = true)
    void insertEmployee(
        @Param("name") String name,
        @Param("email") String email,
        @Param("departmentId") Long departmentId,
        @Param("salary") Double salary,
        @Param("dateOfJoining") Date dateOfJoining,
        @Param("status") String status);

    @Transactional
    @Modifying
    @Query(value = "UPDATE employees SET name = :name, email = :email, department_id = :departmentId, salary = :salary, status = :status WHERE id = :id", nativeQuery = true)
    void updateEmployee(
            @Param("id") Long id,
            @Param("name") String name,
            @Param("email") String email,
            @Param("departmentId") Long departmentId,
            @Param("salary") Double salary,
            @Param("status") String status);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM employees WHERE id = :id",
            nativeQuery = true)
    void deleteEmployee(Long id);


    @Query(value = "SELECT id AS id, name AS name, email AS email, department_id AS departmentId,  salary AS salary, date_of_joining AS dateOfJoining, status AS status " +
            "FROM employees", nativeQuery = true)
    List<CreateEmployeeDTO> getAllEmployees();


    @Query(value = "SELECT id, name, email, department_id AS departmentId, salary, " +
            "date_of_joining AS dateOfJoining, status FROM employees WHERE id = :id", nativeQuery = true)
    CreateEmployeeDTO getEmployeeById(Long id);


    @Query(
        value = "SELECT e.id AS id, e.name AS name,d.department_name AS departmentName" +
        "FROM employees e" +
        "JOIN departments d ON e.department_id = d.department_id",nativeQuery = true)
    List<EmployeeWithDepartmentDTO> getEmployeesWithDepartment();


//    @Query(value = "SELECT e.id AS employeeId,e.name AS employeeName,p.project_name AS projectName" +
//    "FROM employees e" +
//    "JOIN employee_projects ep ON e.id = ep.employee_id" +
//    "JOIN projects p ON ep.project_id = p.project_id" +
//    "WHERE p.project_id = :projectId", nativeQuery = true)
//     List<EmployeeByProjectDTO> getEmployeesByProject(@Param("projectId") Long projectId);

    @Query(value = "SELECT e.id AS employeeId, e.name AS employeeName " +
            "FROM employees e " +
            "JOIN employee_projects ep ON e.id = ep.employee_id " +
            "GROUP BY e.id, e.name " +
            "HAVING COUNT(ep.project_id) > 1", nativeQuery = true)
    List<EmployeeByProjectDTO> getEmployeesByProject(Long projectId);


    @Query(value = " SELECT e.id AS id,e.name AS name" +
        "FROM employees e" +
        "WHERE e.id NOT IN (SELECT employee_id FROM employee_projects)", nativeQuery = true)
    List<EmployeeWithoutProjectDTO> getEmployeesWithoutProject();


     @Query(value = "SELECT " +
        "(SELECT p.project_name FROM projects p WHERE p.project_id = ep.project_id) AS projectName, " +
        "e.name AS employeeName " +
        "FROM employee_projects ep " +
        "LEFT JOIN employees e ON ep.employee_id = e.id",
        nativeQuery = true)
     List<ProjectWiseEmployeeDTO> getProjectWiseEmployees();


     @Query(
        value = "SELECT e.name AS employeeName, e.salary AS salary,d.department_name AS departmentName " +
                "FROM employees e " +
                "JOIN departments d ON e.department_id = d.department_id " +
                "ORDER BY e.salary DESC " +
                "LIMIT 5",nativeQuery = true)
     List<TopHighestPaidEmployeeDTO> getTopHighestPaidEmployees();

    @Query(value = "SELECT e.name AS employeeName, e.date_of_joining AS dateOfJoining" +
        "FROM employees e" +
        "WHERE e.date_of_joining >= DATE_SUB(CURDATE(), INTERVAL :months MONTH)", nativeQuery = true)
    List<RecentlyJoinedEmployeeDTO> getRecentlyJoinedEmployees(int months);

    @Query(value = "SELECT e.name, d.department_name AS departmentName, e.salary " +
            "FROM employees e " +
            "JOIN departments d ON e.department_id = d.department_id " +
            "WHERE (:name IS NULL OR e.name LIKE :name) " +
            "AND (:department IS NULL OR d.department_name LIKE :department) " +
            "AND (:minSalary IS NULL OR e.salary >= :minSalary) " +
            "AND (:maxSalary IS NULL OR e.salary <= :maxSalary)", nativeQuery = true)
    List<Object[]> searchEmployees(@Param("name") String name,
                                   @Param("department") String department,
                                   @Param("minSalary") Double minSalary,
                                   @Param("maxSalary") Double maxSalary);



    @Query(value = "SELECT e.name AS employeeName, COUNT(ep.project_id) AS projectCount" +
        "FROM employees e" +
        "JOIN employee_projects ep ON e.id = ep.employee_id" +
        "GROUP BY e.id, e.name" +
        "HAVING COUNT(ep.project_id) > 1", nativeQuery = true)
    List<MultiProjectEmployeeDTO> getMultiProjectEmployees();



    @Query(value = "SELECT e.name AS employeeName, d.department_name AS departmentName, e.salary AS salary " +
                    "FROM employees e " +
                    "JOIN departments d ON e.department_id = d.department_id " +
                    "WHERE e.salary > ( " +
                    "    SELECT AVG(salary) " +
                    "    FROM employees " +
                    "    WHERE department_id = e.department_id " +
                    ")", nativeQuery = true)
    List<AboveAverageSalaryEmployeeDTO> getAboveAverageSalaryEmployees();


    @Query(value = "SELECT e.name AS employeeName,e.date_of_joining AS dateOfJoining" +
        "FROM employees e" +
        "ORDER BY e.date_of_joining LIMIT 3",nativeQuery = true)
    List<LongestServingEmployeeDTO> getLongestServingEmployees();
}