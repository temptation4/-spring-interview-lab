package com.interview.labs.jpa.repository;

import com.interview.labs.jpa.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.stream.Stream;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    @Query("SELECT c FROM Customer c ORDER BY c.id")
    Stream<Customer> streamAllCustomers();

}