import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialCalculatorTest {

    private final FactorialCalculator calculator = new FactorialCalculator();

    @Test
    void factorialOfZeroShouldReturnOne() {
        assertEquals(1, calculator.factorial(0));
    }

    @Test
    void factorialOfFiveShouldReturnOneHundredTwenty() {
        assertEquals(120, calculator.factorial(5));
    }

    @Test
    void factorialOfNegativeNumberShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-3));
    }
}