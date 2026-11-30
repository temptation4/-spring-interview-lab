package com.interview.labs.jpa.cursor;

import com.interview.labs.jpa.entity.Customer;
import com.interview.labs.jpa.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public long processCustomers() {

        AtomicLong count = new AtomicLong();

        try (Stream<Customer> customers =
                     customerRepository.streamAllCustomers()) {

            customers.forEach(customer -> {

                // Business logic
                System.out.println(
                        "Processing customer: " + customer.getId()
                );

                count.incrementAndGet();
            });
        }

        return count.get();
    }
}