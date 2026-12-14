package com.emillarssen.retech.repository;


import com.emillarssen.retech.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

   Optional<Customer> findByName(String name);
}
