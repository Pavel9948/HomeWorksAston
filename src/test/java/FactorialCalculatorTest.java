import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialCalculatorTest {

    private final FactorialCalculator calculator = new FactorialCalculator();

    @Test
    public void factorialOfZeroShouldReturnOne() {
        Assert.assertEquals(calculator.factorial(0), 1L);
    }

    @Test
    public void factorialOfFiveShouldReturnOneHundredTwenty() {
        Assert.assertEquals(calculator.factorial(5), 120L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void factorialOfNegativeNumberShouldThrowException() {
        calculator.factorial(-3);
    }
}