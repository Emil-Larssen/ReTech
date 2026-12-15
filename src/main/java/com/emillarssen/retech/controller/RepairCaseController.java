package com.emillarssen.retech.controller;


import com.emillarssen.retech.model.RepairCaseState;
import com.emillarssen.retech.service.RepaircaseService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/repaircases")
public class RepairCaseController {

    private final RepaircaseService repaircaseService;

    public RepairCaseController(RepaircaseService repaircaseService) {
        this.repaircaseService = repaircaseService;
    }

    @GetMapping
    public String showCases(Model model) {
        model.addAttribute("repairCases", repaircaseService.getActiveCases());
        return "repaircases";
    }

    @GetMapping("/{id}")
    public String showCase(@PathVariable Long id, Model model, HttpServletRequest request) {
        model.addAttribute("repairCase", repaircaseService.getCaseById(id));
        model.addAttribute("isTechnician", request.isUserInRole("TECHNICIAN"));
        model.addAttribute("isClerk", request.isUserInRole("CLERK"));
        return "repaircase-details";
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

    @PostMapping("/{id}/transition")
    public String transitionCase(@PathVariable Long id,
                                 @RequestParam RepairCaseState newState,
                                 Principal principal) {

        repaircaseService.transitionCase(id, newState, principal.getName());

        return "redirect:/repaircases/" + id;
    }
}
