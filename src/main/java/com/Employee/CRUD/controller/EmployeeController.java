package com.Employee.CRUD.controller;

import com.Employee.CRUD.model.Employee;
import com.Employee.CRUD.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Create employee
    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }

    // List employees
    @GetMapping("/list")
    public List<Employee> getEmployees() {

        return service.getAllEmployees();
    }

    // Update employee
    @PutMapping("/update")
    public Employee updateEmployee(@RequestBody Employee employee) {

        return service.updateEmployee(employee);
    }

    // Delete employee
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {

        service.deleteEmployee(id);
        return "Employee deleted with id: " + id;
    }
}
