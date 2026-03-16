import org.testng.Assert;
import org.testng.annotations.Test;

public class NumberComparatorTest {

    private final NumberComparator comparator = new NumberComparator();

    @Test
    public void shouldReturnFirstGreaterMessage() {
        Assert.assertEquals(comparator.compare(10, 5), "Первое число больше второго");
    }

    @Test
    public void shouldReturnFirstLessMessage() {
        Assert.assertEquals(comparator.compare(3, 7), "Первое число меньше второго");
    }

    @Test
    public void shouldReturnEqualMessage() {
        Assert.assertEquals(comparator.compare(4, 4), "Числа равны");
    }
}