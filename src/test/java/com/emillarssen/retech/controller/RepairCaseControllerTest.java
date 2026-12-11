package com.emillarssen.retech.controller;


import com.emillarssen.retech.TestcontainersConfiguration;
import com.emillarssen.retech.model.Employee;
import com.emillarssen.retech.model.RepairCase;
import com.emillarssen.retech.model.RepairCaseEvent;
import com.emillarssen.retech.model.RepairCaseState;
import com.emillarssen.retech.repository.EmployeeRepository;
import com.emillarssen.retech.repository.RepaircaseRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
public class RepairCaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private RepaircaseRepository repaircaseRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // UC-002 integration test
    @Test
    @WithMockUser(username = "testClerk", roles = "CLERK")
    void EmployeeCanRegisterRepairCase() throws Exception {

        // Verify retrieval of the registration form
        mockMvc.perform(get("/repaircases/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("new-repaircase"));

        // Register new repair case and verify redirect
        mockMvc.perform(post("/repaircases/new")
                        .with(csrf())
                        .param("manufacturer", "Samsung")
                        .param("model", "Galaxy S24")
                        .param("serialNumber", "123456789")
                        .param("faultDescription", "Broken screen")
                        .param("customerName", "Test Customer")
                        .param("inhouse", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/repaircases"));

        entityManager.flush();
        entityManager.clear();

        // Verify newly created repair case is persisted with correct data
        RepairCase repairCase = repaircaseRepository.findByCaseId(1L)
                .orElseThrow();

        assertEquals("Samsung", repairCase.getManufacturer());
        assertEquals("Galaxy S24", repairCase.getModel());
        assertEquals("123456789", repairCase.getSerialNumber());
        assertEquals("Broken screen", repairCase.getFaultDescription());
        assertEquals("Test Customer", repairCase.getCustomer().getName());
        assertEquals(RepairCaseState.REGISTERED, repairCase.getState());

        // Verify initial RepairCaseEvent is persisted correctly
        assertEquals(1, repairCase.getEvents().size());

        RepairCaseEvent event = repairCase.getEvents().getFirst();

        Employee employee = employeeRepository
                .findByUsername("testclerk")
                .orElseThrow();

        assertNotNull(event.getId());
        assertEquals(employee.getId(), event.getEmployee().getId());
        assertNull(event.getPreviousState());
        assertEquals(RepairCaseState.REGISTERED, event.getNewState());
        assertNotNull(event.getTimeStamp());
        assertTrue(event.getSparePartChanges().isEmpty());

    }
}
