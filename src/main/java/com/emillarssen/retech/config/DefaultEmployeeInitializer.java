package com.emillarssen.retech.config;

import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.Role;
import com.emillarssen.retech.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DefaultEmployeeInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DefaultEmployeeInitializer(EmployeeRepository employeeRepository,
                                      PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (employeeRepository.findByUsername("sysadmin").isEmpty()) {

            Employee admin = new Employee(
                    "sysadmin",
                    passwordEncoder.encode("testadminpassword"),
                    Set.of(Role.ADMIN)
            );

            employeeRepository.save(admin);
        }

        if (employeeRepository.findByUsername("testClerk").isEmpty()) {

            Employee clerk = new Employee(
                    "testClerk",
                    passwordEncoder.encode("testclerkpassword"),
                    Set.of(Role.CLERK)
            );

            employeeRepository.save(clerk);
        }

        if (employeeRepository.findByUsername("testTechnician").isEmpty()) {

            Employee technician = new Employee(
                    "testTechnician",
                    passwordEncoder.encode("testtechnicianpassword"),
                    Set.of(Role.TECHNICIAN)
            );

            employeeRepository.save(technician);
        }
    }
}