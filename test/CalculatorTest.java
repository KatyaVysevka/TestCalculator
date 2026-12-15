import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("add")
    class AddTests {

        @ParameterizedTest(name = "{0} + {1} = {2}")
        @CsvSource({
                "2,      3,     5",
                "-2,     -3,    -5",
                "5,      0,     5",
                "0,      0,     0",
                "1.5,    2.25,  3.75",
                "-4.5,   4.5,   0",
                "0.1,    0.2,   0.3"
        })
        @DisplayName("возвращает сумму двух чисел")
        void returnsSumOfTwoNumbers(double a, double b, double expected) {
            assertEquals(expected, calculator.add(a, b), DELTA);
        }
    }

    @Nested
    @DisplayName("subtract")
    class SubtractTests {

        @ParameterizedTest(name = "{0} - {1} = {2}")
        @CsvSource({
                "10,     4,     6",
                "4,      10,    -6",
                "7,      0,     7",
                "0,      5,     -5",
                "0,      0,     0",
                "5.5,    2.25,  3.25",
                "-3.5,   -1.5,  -2",
                "1.1,    0.1,   1.0"
        })
        @DisplayName("вычитает второе число из первого")
        void subtractsSecondNumberFromFirst(double a, double b, double expected) {
            assertEquals(expected, calculator.subtract(a, b), DELTA);
        }
    }

    @Nested
    @DisplayName("multiply")
    class MultiplyTests {

        @ParameterizedTest(name = "{0} * {1} = {2}")
        @CsvSource({
                "6,      7,     42",
                "-6,     7,     -42",
                "-6,     -7,    42",
                "5,      0,     0",
                "0,      5,     0",
                "1,      8.75,  8.75",
                "-2.5,   4,     -10",
                "0.5,    0.25,  0.125"
        })
        @DisplayName("возвращает произведение двух чисел")
        void returnsProductOfTwoNumbers(double a, double b, double expected) {
            assertEquals(expected, calculator.multiply(a, b), DELTA);
        }
    }

    @Nested
    @DisplayName("divide")
    class DivideTests {

        @ParameterizedTest(name = "{0} / {1} = {2}")
        @CsvSource({
                "10,     2,     5",
                "9,      2,     4.5",
                "-10,    2,     -5",
                "10,     -2,    -5",
                "-10,    -2,    5",
                "0,      5,     0",
                "1,      4,     0.25",
                "7.5,    2.5,   3"
        })
        @DisplayName("возвращает результат от деления первого числа на второе")
        void returnsQuotientOfTwoNumbers(double a, double b, double expected) {
            assertEquals(expected, calculator.divide(a, b), DELTA);
        }

        @ParameterizedTest(name = "{0} / 0 -> ArithmeticException")
        @ValueSource(doubles = {0.0, -0.0, 1.0, -1.0, 100.5})
        @DisplayName("при делении на ноль ArithmeticException")
        void throwsArithmeticExceptionWhenDividingByZero(double dividend) {
            ArithmeticException exception = assertThrows(
                    ArithmeticException.class,
                    () -> calculator.divide(dividend, 0.0)
            );
            assertEquals("Division by zero is not allowed", exception.getMessage());
        }
    }

    @Test
    @DisplayName("все четыре операции согласованы между собой")
    void allOperationsAreConsistent() {
        double a = 12.5;
        double b = 2.5;

        assertAll(
                () -> assertEquals(15.0, calculator.add(a, b), DELTA),
                () -> assertEquals(10.0, calculator.subtract(a, b), DELTA),
                () -> assertEquals(31.25, calculator.multiply(a, b), DELTA),
                () -> assertEquals(5.0, calculator.divide(a, b), DELTA)
        );
    }
}