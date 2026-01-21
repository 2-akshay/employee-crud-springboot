package com.Employee.CRUD.service;

import com.Employee.CRUD.model.Employee;
import com.Employee.CRUD.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {



    @Autowired
    private EmployeeRepository repository;

                    // Create Employee
    public Employee saveEmployee(Employee employee) {

        return repository.save(employee);
    }

        // List all employees
    public List<Employee> getAllEmployees() {


        return repository.findAll();
    }

            // Update employee
    public Employee updateEmployee(Employee employee) {

        return repository.save(employee);
    }

        // Delete employee
    public void deleteEmployee(int id) {


        repository.deleteById(id);
    }
}
