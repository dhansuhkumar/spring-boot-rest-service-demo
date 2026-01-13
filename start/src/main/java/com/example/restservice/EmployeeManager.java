package com.example.restservice;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    public Employees getEmployees() {
        Employees employees = new Employees();
        List<Employee> list = new ArrayList<>();

        list.add(new Employee("1", "John", "Doe", "john.doe@example.com", "Software Engineer"));
        list.add(new Employee("2", "Jane", "Smith", "jane.smith@example.com", "Project Manager"));
        list.add(new Employee("3", "Robert", "Brown", "robert.brown@example.com", "Data Analyst"));
        list.add(new Employee("4", "Emily", "Davis", "emily.davis@example.com", "Product Owner"));

        employees.setEmployeeList(list);
        return employees;
    }
}
