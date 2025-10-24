package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    // PODSTAWOWE TESTY
    @Test
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(6, calculator.multiply(2, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }

    // TESTY DLA DOUBLE
    @Test
    void testAddDouble() {
        assertEquals(5.5, calculator.add(2.2, 3.3), 0.0001);
    }

    @Test
    void testDivideDouble() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), 0.0001);
        assertThrows(ArithmeticException.class, () -> calculator.divide(1.0, 0.0));
    }

    // POTĘGOWANIE
    @Test
    void testPower() {
        assertEquals(8, calculator.power(2, 3), 0.0001);
        assertEquals(1, calculator.power(5, 0), 0.0001);
    }

    // PIERWIASTEK KWADRATOWY
    @Test
    void testSqrt() {
        assertEquals(3, calculator.sqrt(9), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
    }

    // PARAMETRYZOWANY TEST DODAWANIA
    @ParameterizedTest
    @CsvSource({
        "1, 2, 3",
        "-1, 1, 0",
        "5, 5, 10"
    })
    void testAddMultiple(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
}