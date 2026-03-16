import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleAreaCalculatorTest {

    private final TriangleAreaCalculator calculator = new TriangleAreaCalculator();

    @Test
    public void shouldCalculateTriangleAreaCorrectly() {
        Assert.assertEquals(calculator.calculateArea(10, 5), 25.0);
    }

    @Test
    public void shouldCalculateTriangleAreaWithDecimalResult() {
        Assert.assertEquals(calculator.calculateArea(3, 5), 7.5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void zeroBaseShouldThrowException() {
        calculator.calculateArea(0, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void negativeHeightShouldThrowException() {
        calculator.calculateArea(5, -2);
    }
}