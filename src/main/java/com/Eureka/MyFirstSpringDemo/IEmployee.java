package com.Eureka.MyFirstSpringDemo;

import Dto.Employee;

import java.util.List;

public interface IEmployee {
    public List<Employee> getEmployees();
    public Employee getEmployeeById(int id);
}
