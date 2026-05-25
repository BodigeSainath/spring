package com.Eureka.MyFirstSpringDemo;

import Dto.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("Employee")
@CrossOrigin(origins = "*")
public class EmployeeController {
    EmployeeImp employeeImp;
    public  EmployeeController(EmployeeImp employeeImp){
      this.employeeImp=employeeImp;
    }

    @GetMapping("{id}")
    public Employee GetEmployeeById(@PathVariable int id) {
        return employeeImp.getEmployeeById(id);
    }
    @GetMapping("/")
    public List<Employee> GetEmployees() {
    return  employeeImp.getEmployees();
    }
    @PostMapping()
    public void AddEmployee(@RequestBody Employee employee) {
    }

    @DeleteMapping("{Id}")
    public void DeleteEmployee(@PathVariable int Id) {

    }

    @PutMapping()
    public void UpdateEmployee(@RequestBody Employee employee) {

    }
}
