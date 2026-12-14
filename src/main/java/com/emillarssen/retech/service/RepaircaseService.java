package com.emillarssen.retech.service;



import com.emillarssen.retech.model.Customer;
import com.emillarssen.retech.model.RepairCase;


import com.emillarssen.retech.repository.CustomerRepository;
import com.emillarssen.retech.repository.RepaircaseRepository;
import org.springframework.stereotype.Service;


@Service
public class RepaircaseService {

    private final RepaircaseRepository repaircaseRepository;
    private final CustomerRepository customerRepository;

    Customer customer;

    public RepaircaseService(RepaircaseRepository repaircaseRepository, CustomerRepository customerRepository) {
        this.repaircaseRepository = repaircaseRepository;
        this.customerRepository = customerRepository;
    }

    public void addCase(String manufacturer, String model, String serialNumber, String faultDescription,
                        String customerName, boolean inhouse){
        if (inhouse) {
            customer = customerRepository.findByName("ReTech")
                    .orElseThrow();
        } else {
            customer = customerRepository.findByName(customerName)
                    .orElseGet(() -> customerRepository.save(
                            new Customer(customerName)));
        }
        repaircaseRepository.save(new RepairCase(customer, manufacturer, model, serialNumber, faultDescription));
    }
}
