package com.Eureka.MyFirstSpringDemo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
@Entity
@Table(name="employees_demo")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="employeeid")
    private Integer EmployeeId;

    @Column(name="firstname")
    private String FirstName;

    @Column(name="lastname")
    private String LastName;




    @Column(columnDefinition = "NUMERIC")
    private Integer Salary;

    @Column(name="Joindate")
    private String JoinDate;

    @Column(name="managerid")
    private Integer ManagerId;
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "deptid")
    private DepartmentEntity department;

    public Integer getEmployeeId() {
        return EmployeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.EmployeeId = employeeId;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        this.FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        this.LastName = lastName;
    }


    public Integer getSalary() {
        return Salary;
    }

    public void setSalary(Integer salary) {
        this.Salary = salary;
    }

    public String getJoinDate() {
        return JoinDate;
    }

    public void setJoinDate(String joinDate) {
        this.JoinDate = joinDate;
    }

    public Integer getManagerId() {
        return ManagerId;
    }

    public void setManagerId(Integer managerId) {
        this.ManagerId = managerId;
    }
}