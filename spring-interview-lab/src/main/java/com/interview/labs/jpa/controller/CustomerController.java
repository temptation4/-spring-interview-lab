package com.interview.labs.jpa.controller;

import com.interview.labs.jpa.cursor.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/process")
    public String processCustomers() {

        long count = customerService.processCustomers();

        return "Total customers processed: " + count;
    }
}
