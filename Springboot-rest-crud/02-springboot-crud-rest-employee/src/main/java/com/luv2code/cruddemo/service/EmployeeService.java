package com.luv2code.cruddemo.service;

import com.luv2code.cruddemo.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();
    Employee findbyId(int theId);

    Employee save(Employee theEmployee);

    void deletebyId(int theId);
}
