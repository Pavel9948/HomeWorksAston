import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberComparatorTest {

    private final NumberComparator comparator = new NumberComparator();

    @Test
    void shouldReturnFirstGreaterMessage() {
        assertEquals("Первое число больше второго", comparator.compare(10, 5));
    }

    @Test
    void shouldReturnFirstLessMessage() {
        assertEquals("Первое число меньше второго", comparator.compare(3, 7));
    }

    @Test
    void shouldReturnEqualMessage() {
        assertEquals("Числа равны", comparator.compare(4, 4));
    }
}