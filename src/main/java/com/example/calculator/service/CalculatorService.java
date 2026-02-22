package com.example.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    // BASIC OPERATIONS
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    // BMI CALCULATION
    public double calculateBMI(double height, double weight) {
        // height in meters, weight in kg
        return weight / (height * height);
    }

    // CURRENCY CONVERSION (Static Rates Example)
    public double convertCurrency(double amount, String from, String to) {

        // Example conversion rates (static)
        double rate = 1.0;

        if (from.equalsIgnoreCase("USD") && to.equalsIgnoreCase("INR")) {
            rate = 83.0;
        } else if (from.equalsIgnoreCase("INR") && to.equalsIgnoreCase("USD")) {
            rate = 1.0 / 83.0;
        } else if (from.equalsIgnoreCase("USD") && to.equalsIgnoreCase("EUR")) {
            rate = 0.92;
        } else if (from.equalsIgnoreCase("EUR") && to.equalsIgnoreCase("USD")) {
            rate = 1.0 / 0.92;
        } else if (from.equalsIgnoreCase(to)) {
            rate = 1.0;
        } else {
            throw new IllegalArgumentException("Currency not supported");
        }

        return amount * rate;
    }
    // SCIENTIFIC OPERATIONS
    public double sqrt(double value) {
        return Math.sqrt(value);
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double sin(double value) {
        return Math.sin(Math.toRadians(value));
    }

    public double cos(double value) {
        return Math.cos(Math.toRadians(value));
    }

    public double tan(double value) {
        return Math.tan(Math.toRadians(value));
    }

    public double log(double value) {
        return Math.log10(value);
    }

    public double ln(double value) {
        return Math.log(value);
    }
}