package com.example.calculator;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {
    private final CalculatorService service = new CalculatorService();

    private BigDecimal run(String op, String a, String b) {
        return service.calculate(op, new BigDecimal(a), new BigDecimal(b));
    }

    @Test
    void basicOperations() {
        assertEquals(new BigDecimal("5"), run("add", "2", "3"));
        assertEquals(new BigDecimal("-1"), run("subtract", "2", "3"));
        assertEquals(new BigDecimal("6"), run("multiply", "2", "3"));
        assertEquals(new BigDecimal("2.5"), run("divide", "5", "2"));
    }

    @Test
    void divideByZeroFails() {
        assertThrows(IllegalArgumentException.class, () -> run("divide", "1", "0"));
    }
}
