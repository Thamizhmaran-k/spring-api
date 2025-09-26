package com.example.employee_spring_api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.employee_spring_api.model.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    
    // Custom method to find an employee by the user-provided employeeId
    Employee findByEmployeeId(String employeeId);
}