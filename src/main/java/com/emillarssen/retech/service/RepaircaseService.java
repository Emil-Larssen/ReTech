package com.emillarssen.retech.service;



import com.emillarssen.retech.model.Customer;
import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.RepairCase;


import com.emillarssen.retech.repository.CustomerRepository;
import com.emillarssen.retech.repository.EmployeeRepository;
import com.emillarssen.retech.repository.RepaircaseRepository;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.Optional;


@Service
public class RepaircaseService {

    private final RepaircaseRepository repaircaseRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;

    Customer customer;

    public RepaircaseService(RepaircaseRepository repaircaseRepository, CustomerRepository customerRepository, EmployeeRepository employeeRepository) {
        this.repaircaseRepository = repaircaseRepository;
        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
    }

    public void addCase(String manufacturer, String model, String serialNumber, String faultDescription,
                        String customerName, boolean inhouse, String username) {
        Employee employee = employeeRepository.findByUsername(username).orElseThrow();
        if (inhouse) {
            customer = customerRepository.findByName("ReTech")
                    .orElseThrow();
        } else {
            customer = customerRepository.findByName(customerName)
                    .orElseGet(() -> customerRepository.save(
                            new Customer(customerName)));
        }
        repaircaseRepository.save(new RepairCase(customer, manufacturer, model, serialNumber, faultDescription, employee));
    }
}
