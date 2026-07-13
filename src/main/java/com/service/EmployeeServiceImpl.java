package com.service;

import com.dao.EmployeeRepository;
import com.entity.Employee;
import com.exceptions.DuplicateEmailException;
import com.exceptions.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    EmployeeRepository employeeRepository;




    @Override
    public List<Employee> findAllEmployees() {

        List<Employee> employeeList = employeeRepository.findAll();

        if (employeeList.isEmpty()) {
            throw new EmployeeNotFoundException("No employee exists");
        }

        return employeeList;
    }

    @Override
    public Employee findEmployee(int empid) {

        Employee employee = employeeRepository.findById(empid)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));
        return employee;
    }

    @Override
    public void deleteEmp(int empid) {
        employeeRepository.deleteById(empid);
    }

    @Override
    public void save(Employee employee) {
        try {
            employeeRepository.save(employee);
        } catch (Exception e) {
            throw new DuplicateEmailException("Email already exist");
        }

    }

    @Override
    public void updateEmployee(Employee employee) {
        Employee existingEmployee = employeeRepository.findById(employee.getEmpid())
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found for updation."));

        existingEmployee.setEmpname(employee.getEmpname());
        existingEmployee.setEmpemail(employee.getEmpemail());
        existingEmployee.setEmppass(employee.getEmppass());
        existingEmployee.setRole(employee.getRole());

        employeeRepository.save(existingEmployee);
    }


}
