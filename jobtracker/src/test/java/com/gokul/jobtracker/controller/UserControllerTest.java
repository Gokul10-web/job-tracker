package com.gokul.jobtracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gokul.jobtracker.dto.LoginRequest;
import com.gokul.jobtracker.dto.LoginResponse;
import com.gokul.jobtracker.security.JwtAuthenticationFilter;
import com.gokul.jobtracker.security.JwtService;
import com.gokul.jobtracker.service.UserService;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;


@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;
    @Test
void testLogin() throws Exception {

    // Arrange
    LoginRequest request = new LoginRequest();
    request.setUsername("gokul");
    request.setPassword("123456");

    LoginResponse response = new LoginResponse("dummy-jwt-token");

    when(userService.loginUser("gokul", "123456"))
            .thenReturn(response);

    // Act & Assert
    mockMvc.perform(post("/users/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token")
                    .value("dummy-jwt-token"));

    verify(userService).loginUser("gokul", "123456");
}
@MockBean
private JwtAuthenticationFilter jwtAuthenticationFilter;

@MockBean
private JwtService jwtService;
}