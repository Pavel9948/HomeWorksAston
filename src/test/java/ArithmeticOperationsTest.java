import org.testng.Assert;
import org.testng.annotations.Test;

public class ArithmeticOperationsTest {

    private final ArithmeticOperations operations = new ArithmeticOperations();

    @Test
    public void shouldAddNumbersCorrectly() {
        Assert.assertEquals(operations.add(5, 3), 8);
    }

    @Test
    public void shouldSubtractNumbersCorrectly() {
        Assert.assertEquals(operations.subtract(5, 3), 2);
    }

    @Test
    public void shouldMultiplyNumbersCorrectly() {
        Assert.assertEquals(operations.multiply(5, 3), 15);
    }

    @Test
    public void shouldDivideNumbersCorrectly() {
        Assert.assertEquals(operations.divide(6, 3), 2.0);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void divisionByZeroShouldThrowException() {
        operations.divide(5, 0);
    }
}