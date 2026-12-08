package com.emillarssen.retech.service;

import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.repository.EmployeeRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class EmployeeAuthenticationAdapter implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public EmployeeAuthenticationAdapter(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username){
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        return User.builder()
                .username(employee.getUsername())
                .password(employee.getPasswordHash())
                .roles(employee.getRoles().stream().map(Enum::name).toArray(String[]::new))
                .build();
    }
}
