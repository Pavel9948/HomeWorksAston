import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithmeticOperationsTest {

    private final ArithmeticOperations operations = new ArithmeticOperations();

    @Test
    void shouldAddNumbersCorrectly() {
        assertEquals(8, operations.add(5, 3));
    }

    @Test
    void shouldSubtractNumbersCorrectly() {
        assertEquals(2, operations.subtract(5, 3));
    }

    @Test
    void shouldMultiplyNumbersCorrectly() {
        assertEquals(15, operations.multiply(5, 3));
    }

    @Test
    void shouldDivideNumbersCorrectly() {
        assertEquals(2.0, operations.divide(6, 3));
    }

    @Test
    void divisionByZeroShouldThrowException() {
        assertThrows(ArithmeticException.class, () -> operations.divide(5, 0));
    }
}