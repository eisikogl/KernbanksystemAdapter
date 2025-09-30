package com.example.vladapter.repository;

import com.example.vladapter.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Custom query methods can go here
}
