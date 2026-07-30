package edu.alphaci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(4, calculator.add(2, 2));
    }

    @Test
    void addsNegativeNumbers() {
        assertEquals(-5, calculator.add(-2, -3));
    }

    @Test
    void subtractsToAPositiveResult() {
        assertEquals(3, calculator.subtract(10, 7));
    }

    @Test
    void subtractsPastZero() {
        assertEquals(-4, calculator.subtract(3, 7));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(42, calculator.multiply(6, 7));
    }

    @Test
    void multipliesByZero() {
        assertEquals(0, calculator.multiply(1234, 0));
    }

    @Test
    void multipliesAcrossSigns() {
        assertEquals(-12, calculator.multiply(-4, 3));
    }

    @Test
    void dividesIntoAFraction() {
        // The point of returning double: integer division would truncate this to 0.
        assertEquals(0.5, calculator.divide(1, 2));
    }

    @Test
    void dividesAcrossSigns() {
        assertEquals(-3.5, calculator.divide(-7, 2));
    }

    @Test
    void dividesWithARecurringResult() {
        // 1/3 has no exact binary representation, so this needs a tolerance
        // rather than an exact comparison.
        assertEquals(0.333333, calculator.divide(1, 3), 0.000001);
    }

    @Test
    void refusesToDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
    }

    @Test
    void explainsWhyItRefusedToDivideByZero() {
        IllegalArgumentException thrown =
                assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));

        assertEquals("Cannot divide by zero", thrown.getMessage());
    }
}
