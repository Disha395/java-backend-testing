package com.example.learningjunit5jupiter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;
/*
Notes -
@ValueSource works well for individual values
@CsvSource works well for simple combinations
@MethodSource if you want to supply complex test data, objects, or dynamically generated inputs
 */

public class CalculatorTests {

//    Calculator calculator;
//    @BeforeEach
//    void setUp() {
//        calculator = new Calculator();
//    }
//
//    @Test
//    void shouldAddTwoNumbers() {
//        assertEquals(30, calculator.add(10, 20));
//    }
//
//    @Test
//    void shouldSubtractTwoNumbers() {
//        assertEquals(-10, calculator.subtract(10, 20));
//    }
//
//    @Test
//    void shouldMultiplyTwoNumbers() {
//        assertEquals(200, calculator.multiply(10, 20));
//    }


    @Test
    @DisplayName("Should throw an exception when dividing by zero")
    void shouldThrowExceptionWhenDividingByZero1() {
        Calculator calculator = new Calculator();

        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(20, 0)
        );
    }

    @Test
    void shouldAddTwoNumbers(){
        //Arrange - create the obj required for the test
        Calculator calculator = new Calculator();

        //Act - execute the method you are testing
        int res = calculator.add(10, 20);

        //Assert - verify that the actual result matches the expected output
        assertEquals(30, res);

    }

    @Test
    void shouldSubtractTwoNumbers(){

        //Arrange - create the obj required for the test
        Calculator calculator = new Calculator();

        //Act - execute the method being tested
        int res = calculator.subtract(10, 20);

        //assert
        assertEquals(-10, res);

    }

    @Test
    void shouldMultiplyTwoNumbers(){
        Calculator calculator = new Calculator();
        int res = calculator.multiply(10, 20);
        assertEquals(200, res);
    }

    @Test
    void shouldDivideTwoNumbers(){
        Calculator calculator = new Calculator();
        int res = calculator.divide(100, 20);
        assertEquals(5, res);
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {

        Calculator calculator = new Calculator();

        //assertThrows returns the exception object so it allows to be inspected
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(20, 0)
        );

        assertEquals("/ by zero", exception.getMessage());
    }

    @Test
    void shouldPerformBasicCalculations() {

        Calculator calculator = new Calculator();

        assertAll( //runs all test and reports the error summary
                () -> assertEquals(30, calculator.add(10, 20)),
                () -> assertEquals(-10, calculator.subtract(10, 20)),
                () -> assertEquals(200, calculator.multiply(10, 20)),
                () -> assertEquals(5, calculator.divide(100, 20))
        );
    }

    @ParameterizedTest
    @CsvSource({
            "10, 20, 30",
            "5, 5, 10",
            "-5, 10, 5",
            "0, 0, 0",
            "-10, -20, -30"
    })
    void shouldAddTwoNumbers(int a, int b, int expected) {

        Calculator calculator = new Calculator();

        assertEquals(expected, calculator.add(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "10, 20, -10",
            "5, 5, 0",
            "-5, 10, -15",
            "0, 0, 0",
            "-10, -20, 10"
    })
    void shouldSubtractTwoNumbers(int a, int b, int expected) {

        Calculator calculator = new Calculator();

        assertEquals(expected, calculator.subtract(a, b));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 100, 999}) //test ran 5 times
    void shouldReturnTrueForPositiveNumbers(int a) {
        Calculator calculator = new Calculator();
        assertTrue(calculator.isPositive(a));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -5, -100, -999}) //test ran 5 times
    void shouldReturnFalseForNonPositiveNumbers(int a) {
        Calculator calculator = new Calculator();
        assertFalse(calculator.isPositive(a));
    }

    @ParameterizedTest
    @MethodSource("additionTestCases")
    void shouldAddTwoNumbers1(int a, int b, int expected) {

        Calculator calculator = new Calculator();

        assertEquals(expected, calculator.add(a, b));
    }

    static Stream<Arguments> additionTestCases() {
        return Stream.of(
                Arguments.of(10, 20, 30),
                Arguments.of(5, 5, 10),
                Arguments.of(-5, 10, 5),
                Arguments.of(0, 0, 0),
                Arguments.of(-10, -20, -30)
        );
    }

    @ParameterizedTest
    @MethodSource("multiplicationTestCases") //ran 5 times once per argument
    void shouldMultiplyTwoNumbers1(int a, int b, int expected) {

        Calculator calculator = new Calculator();

        assertEquals(expected, calculator.multiply(a, b));
    }

    //static cause a new object is created by junit everytime a new test runs so it can call it without creating an object
    static Stream<Arguments> multiplicationTestCases() {
        return Stream.of(
                Arguments.of(10, 20, 200),
                Arguments.of(5, 5, 25),
                Arguments.of(-5, 10, -50),
                Arguments.of(0, 0, 0),
                Arguments.of(-10, -20, 200)
        );
    }

    @Nested
    @DisplayName("Addition tests")
    class AdditionTests {

        @Test
        void shouldAddTwoNumbers() {
            Calculator calculator = new Calculator();

            assertEquals(30, calculator.add(10, 20));
        }

        @Test
        void shouldHandleNegativeNumbers() {
            Calculator calculator = new Calculator();

            assertEquals(5, calculator.add(-5, 10));
        }
    }

    @Nested
    @DisplayName("Division tests")
    class DivisionTests {

        @Test
        void shouldDivideTwoNumbers() {
            Calculator calculator = new Calculator();

            assertEquals(5, calculator.divide(100, 20));
        }

        @Test
        void shouldThrowExceptionWhenDividingByZero() {
            Calculator calculator = new Calculator();

            assertThrows(
                    ArithmeticException.class,
                    () -> calculator.divide(20, 0)
            );
        }
    }



}
