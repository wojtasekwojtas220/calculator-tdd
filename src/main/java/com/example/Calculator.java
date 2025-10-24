package com.example;

public class Calculator {

    // dodawanie
    public int add(int a, int b) {
        return a + b;
    }

    // odejmowanie
    public int subtract(int a, int b) {
        return a - b;
    }

    // mnożenie
    public int multiply(int a, int b) {
        return a * b;
    }

    // dzielenie
    public int divide(int a, int b) {
        if(b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }

    // dodawanie double
    public double add(double a, double b) {
        return a + b;
    }

    // dzielenie double
    public double divide(double a, double b) {
        if(b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }

    // potęgowanie
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    // pierwiastek kwadratowy
    public double sqrt(double value) {
        if(value < 0) throw new IllegalArgumentException("Cannot sqrt negative number");
        return Math.sqrt(value);
    }
}
