package com.example.__Mockito;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
    public int divide(int a, int b) {
        return a / b;
    }

    public void printResult(int result) {
        System.out.println("Result: " + result);
    }}