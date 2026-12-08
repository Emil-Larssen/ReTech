package com.emillarssen.retech.controller;

import com.emillarssen.retech.TestcontainersConfiguration;
import com.emillarssen.retech.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;


    //UC-001
    @Test
    void adminCanCreateEmployee() throws Exception {

        // Authenticate as sysadmin
        MockHttpSession session = (MockHttpSession) mockMvc
                .perform(formLogin()
                        .user("sysadmin")
                        .password("testadminpassword"))
                .andExpect(authenticated().withRoles("ADMIN"))
                .andReturn()
                .getRequest()
                .getSession(false);

        // Access employee management
        mockMvc.perform(get("/admin/employees")
                        .session(session))
                .andExpect(status().isOk());

        // Create employee
        String redirectUrl = mockMvc.perform(post("/admin/employees")
                        .session(session)
                        .with(csrf())
                        .param("username", "testemployee")
                        .param("password", "testpassword")
                        .param("roles", "TECHNICIAN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/employees"))
                .andReturn()
                .getResponse()
                .getRedirectedUrl();

        // Verify persistence
        assertTrue(employeeRepository
                .findByUsername("testemployee").isPresent());

        // Verify the resulting employee overview
        mockMvc.perform(get(redirectUrl)
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("testemployee")));
    }
}