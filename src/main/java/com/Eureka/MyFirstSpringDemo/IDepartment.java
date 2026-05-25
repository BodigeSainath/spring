package com.Eureka.MyFirstSpringDemo;

import java.util.List;

public interface IDepartment {
    public List<DepartmentEntity> getAllDepartments();
    public DepartmentEntity getDepartmentById(Integer Id);
}
