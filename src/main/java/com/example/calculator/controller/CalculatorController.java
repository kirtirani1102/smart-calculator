package com.example.calculator.controller;

import com.example.calculator.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CalculatorController {

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    // BASIC ENDPOINTS

    @GetMapping("/add")
    public double add(@RequestParam double a,
                      @RequestParam double b) {
        return service.add(a, b);
    }

    @GetMapping("/subtract")
    public double subtract(@RequestParam double a,
                           @RequestParam double b) {
        return service.subtract(a, b);
    }

    @GetMapping("/multiply")
    public double multiply(@RequestParam double a,
                           @RequestParam double b) {
        return service.multiply(a, b);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam double a,
                         @RequestParam double b) {
        return service.divide(a, b);
    }

    // SCIENTIFIC ENDPOINTS

    @GetMapping("/sqrt")
    public double sqrt(@RequestParam double value) {
        return service.sqrt(value);
    }

    @GetMapping("/power")
    public double power(@RequestParam double base,
                        @RequestParam double exponent) {
        return service.power(base, exponent);
    }

    @GetMapping("/sin")
    public double sin(@RequestParam double value) {
        return service.sin(value);
    }

    @GetMapping("/cos")
    public double cos(@RequestParam double value) {
        return service.cos(value);
    }

    @GetMapping("/tan")
    public double tan(@RequestParam double value) {
        return service.tan(value);
    }

    @GetMapping("/log")
    public double log(@RequestParam double value) {
        return service.log(value);
    }

    @GetMapping("/ln")
    public double ln(@RequestParam double value) {
        return service.ln(value);
    }
    // BMI ENDPOINT
    @GetMapping("/bmi")
    public double bmi(@RequestParam double height,
                      @RequestParam double weight) {
        return service.calculateBMI(height, weight);
    }

    // CURRENCY CONVERSION ENDPOINT
    @GetMapping("/convert")
    public double convert(@RequestParam double amount,
                          @RequestParam String from,
                          @RequestParam String to) {
        return service.convertCurrency(amount, from, to);
    }
}