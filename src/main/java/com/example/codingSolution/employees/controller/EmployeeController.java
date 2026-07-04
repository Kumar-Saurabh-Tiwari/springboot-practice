package com.example.codingSolution.employees.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.codingSolution.employees.model.Employee;
import com.example.codingSolution.employees.service.EmployeeServices;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    EmployeeServices employeeServices;

    @Autowired
    public EmployeeController(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }

    @PostMapping("/process")
    public Map<String, Object> handleEmployeeData(@RequestBody List<Employee> employees) {
        return employeeServices.processAndSave(employees);
    }

    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return employeeServices.getAllStoredEmployees();
    }
}
