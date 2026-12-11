package com.exemple;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void preparer() { calc = new Calculator(); }

    @Test void testAddition()       { assertEquals(5, calc.addition(2, 3)); assertEquals(0, calc.addition(-1, 1)); }
    @Test void testSoustraction()   { assertEquals(2, calc.soustraction(5, 3)); }
    @Test void testMultiplication() { assertEquals(6, calc.multiplication(2, 3)); }
    @Test void testDivision()       { assertEquals(2.5, calc.division(5, 2), 0.001); }
    @Test void testDivisionParZero() {
        Exception e = assertThrows(ArithmeticException.class, () -> calc.division(1, 0));
        assertEquals("Division par zéro impossible", e.getMessage());
    }
}
