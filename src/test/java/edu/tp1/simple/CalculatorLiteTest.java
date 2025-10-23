package edu.tp1.simple;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorLiteTest {

    private final CalculatorLite calculator = new CalculatorLite();

    @Test
    void shouldSumTwoNumbers() {
        assertEquals(7, calculator.add(3, 4), "3 + 4 doit être 7");
        assertEquals(-1, calculator.add(2, -3), "2 + (-3) doit être -1");
    }

    @Test
    void shouldSubstractTwoNumbers() {
        assertEquals(-1, calculator.subtract(3, 4), "3 - 4 doit être -1");
        assertEquals(5, calculator.subtract(2, -3), "2 - (-3) doit être 5");
    }

    @Test
    void shouldMultiplyTwoNumbers() {
        assertEquals(12, calculator.multiply(3, 4), "3 * 4 doit être 12");
        assertEquals(-6, calculator.multiply(2, -3), "2 * (-3) doit être -6");
        assertEquals(0, calculator.multiply(123, 0), "123 * 0 doit être 0");
    }

    @Test
    void shouldDivideTwoNumbers() {
        assertEquals(2, calculator.divide(9, 4), "9 / 4 doit être 2 (division entière)");
        assertEquals(-3, calculator.divide(9, -3), "9 / -3 doit être -3 (division entière)");   
    }

    @Test
    void divideByZeroShouldThrow() {
        // Tester la division par zéro : doit lever IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(1, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}

