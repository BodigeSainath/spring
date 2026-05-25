package com.Eureka.MyFirstSpringDemo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.Eureka.MyFirstSpringDemo.DepartmentServiceImp;
import java.util.List;

@RestController
@RequestMapping("/department")
@CrossOrigin(origins = "http://localhost:4200")
public class DepartmentController {
    public  final DepartmentServiceImp departmentServiceImp;
    public DepartmentController(DepartmentServiceImp departmentServiceImp){
        this.departmentServiceImp=departmentServiceImp;
    }
    @GetMapping("/")
    public List<DepartmentEntity> getAllDepartments(){
        try {
            List<DepartmentEntity> entityList=this.departmentServiceImp.getAllDepartments();
            return  entityList;
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    return  List.of();
}
    @GetMapping("{Id}")
    public DepartmentEntity GetDepartmentById(@PathVariable Integer Id) {
        DepartmentEntity department= this.departmentServiceImp.getDepartmentById(Id);
        return department;
    }
    @PostMapping("/")
    public void AddDepartment(@RequestBody DepartmentEntity department) {

    }

    @DeleteMapping("{Id}")
    public void DeleteEmployee(@PathVariable Integer Id) {

    }



}
