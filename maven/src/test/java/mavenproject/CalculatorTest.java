package mavenproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test cases for Calculator class.
 */
public class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void testAddition() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(-1, calc.add(-2, 1));
    }

    @Test
    void testSubtraction() {
        assertEquals(1, calc.sub(3, 2));
        assertEquals(-3, calc.sub(-2, 1));
    }

    @Test
    void testMultiplication() {
        assertEquals(6, calc.mul(2, 3));
        assertEquals(-2, calc.mul(-2, 1));
    }

    @Test
    void testDivision() {
        assertEquals(2, calc.div(6, 3));
        assertEquals(-2, calc.div(-4, 2));
    }

    @Test
    void testDivisionByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.div(5, 0));
    }
}