package com.interview.labs.core.configurationProperties.controller;

import com.interview.labs.core.configurationProperties.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employeeConfigController")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/config")
    public String getEmployee() {
        return employeeService.getEmployeeDetails();
    }
}
