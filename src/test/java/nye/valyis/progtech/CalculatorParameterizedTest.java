package nye.valyis.progtech;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Parameterized Test Examples")
class CalculatorParameterizedTest {

    @ParameterizedTest(name = "{0} × {1} = {2}")
    @MethodSource("multiplicationData")
    @DisplayName("Test multiplication with various inputs")
    void testMultiplication(int a, int b, int expected) {
        Calculator calculator = new Calculator();
        assertEquals(expected, calculator.multiply(a, b));
    }

    static Stream<Arguments> multiplicationData() {
        return Stream.of(
                Arguments.of(2, 3, 6),
                Arguments.of(0, 5, 0),
                Arguments.of(-2, 4, -8),
                Arguments.of(10, 10, 100)
        );
    }
}