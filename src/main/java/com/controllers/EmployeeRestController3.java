package com.controllers;

import com.entity.Employee;
import com.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v3")
public class EmployeeRestController3 {
    @Autowired
    EmployeeService employeeService;

//all employee

    @GetMapping("/employees")//localhost:8080/v3/employees > endPoint
    public ResponseEntity<?> allEmployees(){

       List<Employee> listOfEmployees= employeeService.findAllEmployees();

           return  ResponseEntity.ok().body(listOfEmployees);
        }
    //api to provide a particular employee(on the basis of id)

    @GetMapping("/employees/{empid}")//localhost:8080/v2/employees > endPoint
    public  ResponseEntity<?> fetchEmployees(@PathVariable int empid){

        Employee employee =employeeService.findEmployee(empid);

        return  ResponseEntity.ok().body(employee);

    }


    @DeleteMapping("/employees/{empid}")
    public ResponseEntity<String>deleteEmployee(@PathVariable int empid){

        Employee employee = employeeService.findEmployee(empid);
        employeeService.deleteEmp(empid);
        return ResponseEntity.status(HttpStatus.OK).body("deletion done");
    }
    //registration
    @PostMapping("/employees")
    public ResponseEntity<String> doRegistration(@RequestBody Employee employee){
        //i want to save employee
        employeeService.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body("registration done");

    }

    @PutMapping("/employees/{empid}")
    public ResponseEntity<String> updateEmployee(@PathVariable int empid,
                                                 @RequestBody Employee employee) {

        employee.setEmpid(empid);

        employeeService.updateEmployee(employee);

        return ResponseEntity
                .ok("Employee updated successfully.");
    }

}
