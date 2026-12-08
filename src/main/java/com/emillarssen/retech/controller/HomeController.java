package com.emillarssen.retech.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(HttpServletRequest request) {

        if (request.isUserInRole("ADMIN")) {
            return "redirect:/admin/employees";
        }

        return "redirect:/repaircases";
    }
}