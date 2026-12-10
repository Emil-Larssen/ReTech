package com.emillarssen.retech.service;

import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.Role;
import com.emillarssen.retech.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public void addEmployee(String username, String password, Set<Role> roles) {
        Employee employee = new Employee(username, passwordEncoder.encode(password), roles);
        employeeRepository.save(employee);
    }
}