package com.example.calculator;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void addReturnsResult() throws Exception {
        mvc.perform(get("/api/add?a=2&b=3"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.result").value(5));
    }

    @Test
    void divideByZeroReturns400() throws Exception {
        mvc.perform(get("/api/divide?a=1&b=0"))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.error").value("Cannot divide by zero"));
    }
}
