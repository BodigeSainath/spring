package com.Eureka.MyFirstSpringDemo;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImp implements IDepartment{
    public DepartmentRepository departmentRepository;
    public DepartmentServiceImp(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }
    @Override
    public List<DepartmentEntity> getAllDepartments() {
    List<DepartmentEntity> dept=departmentRepository.findAll();
        return dept;
    }

    @Override
    public DepartmentEntity getDepartmentById(Integer Id) {
        Optional<DepartmentEntity> dbDept=this.departmentRepository.findById(Id);
        if(dbDept.isPresent()){
            var department=dbDept.get();
            return  department;
        }
        return new DepartmentEntity();
    }
}
