package com.example.calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public BigDecimal calculate(String operation, BigDecimal a, BigDecimal b) {
        return switch (operation) {
            case "add" -> a.add(b);
            case "subtract" -> a.subtract(b);
            case "multiply" -> a.multiply(b);
            case "divide" -> {
                if (b.signum() == 0) throw new IllegalArgumentException("Cannot divide by zero");
                yield a.divide(b, MathContext.DECIMAL64);
            }
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };
    }
}
