package com.example.codingSolution.employees.model;

public class Employee {
    private String email;
    private String department;
    private double salary;

    public Employee(String email, String department, double salary) {
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}