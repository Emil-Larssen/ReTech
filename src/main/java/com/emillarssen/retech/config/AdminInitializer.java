package com.emillarssen.retech.config;

import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.Role;
import com.emillarssen.retech.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(EmployeeRepository employeeRepository,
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
    }
}