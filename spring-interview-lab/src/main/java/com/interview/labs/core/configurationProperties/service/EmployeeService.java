package com.interview.labs.core.configurationProperties.service;

import com.interview.labs.core.configurationProperties.EmployeeProperties;
import org.springframework.stereotype.Service;

@Service("employeeConfigService")
public class EmployeeService {

    private final EmployeeProperties properties;

    public EmployeeService(EmployeeProperties properties) {
        this.properties = properties;
    }

    public String getEmployeeDetails() {

        return "Name: " + properties.getName()
                + ", Email: " + properties.getEmail()
                + ", Age: " + properties.getAge()
                + ", Department: " + properties.getDepartment();
    }
}