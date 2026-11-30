package nye.valyis.progtech;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Calculator additional tests")
class CalculatorExtraTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({"0,0,0", "-2,-3,-5", "-4,4,0", "7,0,7", "2147483647,1,-2147483648"})
    @DisplayName("Addition: zero, negative and overflow cases")
    void testAdd(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @Test
    @DisplayName("Multiplication of negative numbers")
    void testMultiplyNegative() {
        assertEquals(6, calculator.multiply(-2, -3));
        assertEquals(-6, calculator.multiply(-2, 3));
    }

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({"10,2,5", "-9,3,-3", "9,-3,-3", "0,5,0", "1,4,0.25"})
    @DisplayName("Division: negative, zero numerator and fractional results")
    void testDivide(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 0.0001);
    }

    @Test
    @DisplayName("Division by zero throws with the expected message")
    void testDivideByZeroMessage() {
        Exception e = assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(1, 0));
        assertEquals("Division by zero is not allowed", e.getMessage());
    }

    @Test
    @DisplayName("Negative zero divisor is also rejected")
    void testDivideByNegativeZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, -0.0));
    }
}
