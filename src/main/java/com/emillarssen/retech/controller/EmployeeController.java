package com.emillarssen.retech.controller;

import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.Role;
import com.emillarssen.retech.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

@Controller
@RequestMapping("/admin/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public String showEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employee-management";
    }

    @PostMapping
    public String addEmployee(@RequestParam String username,@RequestParam String password, @RequestParam Set<Role> roles) {
            employeeService.addEmployee(username, password, roles);
        return "redirect:/admin/employees";
    }
}