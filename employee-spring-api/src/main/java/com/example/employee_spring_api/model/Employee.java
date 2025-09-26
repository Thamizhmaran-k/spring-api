package com.example.employee_spring_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "employees")
public class Employee {

    @Id
    private String id; // MongoDB's default unique ID

    private String employeeId; // The user-provided ID
    private String employeeName;
    private String employeeEmail;
    private String location;
}