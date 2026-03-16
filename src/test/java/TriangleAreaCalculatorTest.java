import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleAreaCalculatorTest {

    private final TriangleAreaCalculator calculator = new TriangleAreaCalculator();

    @Test
    void shouldCalculateTriangleAreaCorrectly() {
        assertEquals(25.0, calculator.calculateArea(10, 5));
    }

    @Test
    void shouldCalculateTriangleAreaWithDecimalResult() {
        assertEquals(7.5, calculator.calculateArea(3, 5));
    }

    @Test
    void zeroBaseShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateArea(0, 5));
    }

    @Test
    void negativeHeightShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateArea(5, -2));
    }
}