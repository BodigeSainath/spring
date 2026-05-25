package com.Eureka.MyFirstSpringDemo;

import Dto.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeImp implements IEmployee {

    @Override
    public List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        Employee employee = new Employee();
        employee.id = 1;
        employee.name = "John Smith";
        employees.add(employee);

        Employee employee2 = new Employee();
        employee2.id = 2;
        employee2.name = "Roger Smith";
        employees.add(employee2);

        return employees;
    }

    @Override
    public Employee getEmployeeById(int id) {
        Employee employee = new Employee();
        employee.id = 1;
        employee.name = "John Smith";
        return employee;
    }
}
