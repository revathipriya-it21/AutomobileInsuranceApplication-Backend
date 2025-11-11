package com.hexa.Automobile.Insurance;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hexa.Automobile.Insurance.dto.AuthRequest;
import com.hexa.Automobile.Insurance.service.AuthService;
import com.hexa.Automobile.Insurance.service.ProposalService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AutomobileInsuranceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @SuppressWarnings("removal")
    @MockBean
    private AuthService authService;

    @SuppressWarnings("removal")
    @MockBean
    private ProposalService proposalService;

    @Test
    @WithMockUser
    void registerUser_shouldReturnOk_whenRequestIsValid() throws Exception {

        when(authService.register(anyString(), anyString(), anyString(), anyString(), anyString()))
                .thenReturn(null);

        AuthRequest req = new AuthRequest();
        req.setName("Alice");
        req.setEmail("alice+" + System.currentTimeMillis() + "@example.com");
        req.setPassword("password123");
        req.setPhone("9991112222");
        req.setRole("CUSTOMER");

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string("User registered successfully!"));
    }

    @Test
    @WithMockUser
    void login_shouldReturnToken_whenCredentialsAreCorrect() throws Exception {
        when(authService.login(anyString(), anyString())).thenReturn("mocked-jwt-token");

        AuthRequest login = new AuthRequest();
        login.setEmail("alice@example.com");
        login.setPassword("password123");

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(login)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mocked-jwt-token"));
    }

    @Test
    @WithMockUser(username = "cust@example.com", roles = {"CUSTOMER"})
    void customerHello_shouldReturnGreeting_whenAuthenticatedAsCustomer() throws Exception {
        mockMvc.perform(get("/api/customer/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Customer! You are authenticated."));
    }

    @Test
    @WithMockUser(username = "officer@example.com", roles = {"OFFICER"})
    void officerHello_shouldReturnGreeting_whenAuthenticatedAsOfficer() throws Exception {
        mockMvc.perform(get("/api/officer/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Officer!"));
    }

    @Test
    @WithMockUser(username = "officer@example.com", roles = {"OFFICER"})
    void getAllProposals_shouldReturnEmptyList_whenNoneExist() throws Exception {
        when(proposalService.getAllProposals()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/proposals/all"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}
