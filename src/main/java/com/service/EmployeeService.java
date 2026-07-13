package com.service;

import com.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAllEmployees();


    Employee findEmployee(int empid);

    void deleteEmp(int empid);

    void save(Employee employee);

    void updateEmployee(Employee employee);
}
