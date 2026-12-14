package com.emillarssen.retech.controller;


import com.emillarssen.retech.service.RepaircaseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
@RequestMapping("/repaircases")
public class RepairCaseController {

    private final RepaircaseService repaircaseService;

    public RepairCaseController(RepaircaseService repaircaseService) {
        this.repaircaseService = repaircaseService;
    }

    @GetMapping
    public String showCases() {
        return "repaircases";
    }

    @GetMapping("/new")
    public String newCase(){
        return "new-repaircase";
    }

    @PostMapping("/new")
    public String addCase(@RequestParam String manufacturer, @RequestParam String model, @RequestParam String serialNumber,
                          @RequestParam String faultDescription, @RequestParam String customerName, 
                          @RequestParam(defaultValue = "false") boolean inhouse, Principal principal){
        repaircaseService.addCase(manufacturer, model, serialNumber, faultDescription, customerName, inhouse, principal.getName());
        return "redirect:/repaircases";
    }
}
