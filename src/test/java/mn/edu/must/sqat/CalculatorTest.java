package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тооны үржвэр")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваах")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг бутархай үр дүнг тэг рүү таслах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагч")
    void divideNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: тэг хүртвэр")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 2));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа үүснэ")
    void divideByZeroThrows() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    @DisplayName("percentOf: 25 хувь")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 0.000001);
    }

    @Test
    @DisplayName("percentOf: бутархай хувь")
    void percentOfFractional() {
        assertEquals(33.333333, calc.percentOf(1, 3), 0.000001);
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.000001);
    }
}
