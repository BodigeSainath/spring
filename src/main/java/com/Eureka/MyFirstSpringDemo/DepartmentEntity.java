package com.Eureka.MyFirstSpringDemo;

import Dto.Employee;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="departments_demo")
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="deptid")
    private Integer DepartmentId;
    @JsonManagedReference
    @OneToMany(mappedBy = "department",fetch = FetchType.LAZY)
//    @JoinColumn(name = "deptid")
    List<EmployeeEntity> employees;
    public List<EmployeeEntity> getEmployees() {
        return employees;
    }
    public void setEmployees(List<EmployeeEntity> employees) {
        this.employees = employees;
    }
    public Integer getDepartmentId() {
        return DepartmentId;
    }
    public void setDepartmentId(Integer departmentId) {
        DepartmentId = departmentId;
    }
    @Column(name="departname")
    private String DepartmentName;
    public String getDepartmentName() {
        return DepartmentName;
    }
    public void setDepartmentName(String departmentName) {
        DepartmentName = departmentName;
    }



    // List<Employee> employees;
}

