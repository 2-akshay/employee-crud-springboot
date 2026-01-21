package com.Employee.CRUD.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "employee-CRUD")
public class Employee {

    @Id
    private int id;
    private String name;
    private String email;
    private String phoneNumber;
    private String department;
    private String designation;
    private double salary;

}