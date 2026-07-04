package com.example.codingSolution.employees.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.codingSolution.employees.model.Employee;

@Service
public class EmployeeServices {

    // This in-memory list stores the data
    private final List<Employee> storage = new ArrayList<>();

    public Map<String, Object> processAndSave(List<Employee> employees) {
        // 1. Validation for duplicates
        Set<String> seenEmails = new HashSet<>();
        for (Employee e : employees) {
            if (!seenEmails.add(e.getEmail())) {
                throw new IllegalArgumentException("Duplicate email found: " + e.getEmail());
            }
        }

        // Save to our in-memory list
        storage.addAll(employees);

        // 2. Calculations
        Map<String, Long> countMap = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        Map<String, Optional<Double>> salaryMap = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment, 
             Collectors.mapping(Employee::getSalary, Collectors.maxBy(Double::compare))));

        // 3. Prepare response
        Map<String, Object> result = new HashMap<>();
        result.put("employeeCount", countMap);
        result.put("maxSalary", salaryMap);
        
        return result;
    }

    public List<Employee> getAllStoredEmployees() {
        return storage;
    }
}