package com.example.javaapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void registerSuccess() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "test@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully."));
    }

    @Test
    void registerDuplicateEmail() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "duplicate@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isOk());

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "duplicate@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Email is duplicate."));
    }

    @Test
    void registerWeakPassword() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "weak@example.com")
                        .param("password", "password"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Password must be at least 10 characters and include uppercase, lowercase, number, and punctuation."));
    }

    @Test
    void registerMissingField() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void loginSuccess() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "login@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isOk());

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "login@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Login successful"));
    }

    @Test
    void loginEmailNotFound() throws Exception {
        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "nope@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Email not exist."));
    }

    @Test
    void loginWrongPassword() throws Exception {
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "wrongpass@example.com")
                        .param("password", "Abcd!23456"))
                .andExpect(status().isOk());

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "wrongpass@example.com")
                        .param("password", "Wrong!12345"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Password not match."));
    }

    @Test
    void loginMissingField() throws Exception {
        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("password", "Abcd!23456"))
                .andExpect(status().isBadRequest());
    }
}
