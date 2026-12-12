package com.example.spring_boot_testing.controller;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
/*
Tells Spring to configure the MVC testing environment for GreetingController.
It doesn't load all your application services and repositories.
 */
@WebMvcTest(GreetingController.class)
class GreetingControllerTest {

    @Autowired
    private MockMvc mockMvc; //MockMvc lets us simulate HTTP requests without starting an actual web server.

    @Test
    void shouldReturnGreeting() throws Exception {

        mockMvc.perform(get("/hello")) //Simulates a GET request to /hello.
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Alex!"));
    }

    @Test
    void shouldReturnGreetingForDynamicName() throws Exception{
        mockMvc.perform(get("/hello/Alex"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Alex!"));
    }

    @Test
    void shouldReturnGreetingForRequestParams() throws Exception{
        mockMvc.perform(get("/greet")
                        .param("name", "Alex"))
                .andExpect(status().isOk())
                .andExpect(content().string("Welcome, Alex!"));    }

    @Test
    void shouldReturnBadRequestWhenNameIsMissing() throws Exception {

        mockMvc.perform(get("/greet"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldCreateUser() throws Exception {

        String requestBody = """
            {
                "name": "Alex",
                "email": "alex@example.com"
            }
            """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                //JSONPath lets us inspect individual fields inside a JSON response.
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Alex"))
                .andExpect(jsonPath("$.email").value("alex@example.com"));
    }


    @Test
    void shouldReturnBadRequestWhenNameIsBlank() throws Exception {

        String requestBody = """
            {
                "name": "",
                "email": "alex@example.com"
            }
            """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
    @Test
    void shouldReturnBadRequestWhenEmailIsInvalid() throws Exception {

        String requestBody = """
            {
                "name": "Alex",
                "email": "not-an-email"
            }
            """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenNameIsTooShort() throws Exception {

        String requestBody = """
            {
                "name": "A",
                "email": "alex@example.com"
            }
            """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }




}

