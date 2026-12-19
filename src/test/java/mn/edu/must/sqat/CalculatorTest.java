package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertAll;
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
    @DisplayName("multiply: 0-ээр үржвэл 0")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
        assertEquals(0, calc.multiply(0, 5));
    }

    @Test
    @DisplayName("multiply: 1-ээр үржвэл тоо өөрөө")
    void multiplyByOne() {
        assertEquals(7, calc.multiply(7, 1));
    }

    @Test
    @DisplayName("multiply: нэг тал нь сөрөг бол үр дүн сөрөг")
    void multiplyOneNegative() {
        assertEquals(-6, calc.multiply(-2, 3));
    }

    @Test
    @DisplayName("multiply: хоёул сөрөг бол үр дүн эерэг")
    void multiplyBothNegative() {
        assertEquals(6, calc.multiply(-2, -3));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваагдана")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: бутархай хэсгийг 0 руу тайрна")
    void divideTruncatesTowardZero() {
        assertAll(
            () -> assertEquals(3, calc.divide(7, 2)),
            () -> assertEquals(-3, calc.divide(-7, 2)));
    }

    @Test
    @DisplayName("divide: 0-ийг хуваахад 0")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагч")
    void divideNegativeDivisor() {
        assertEquals(-5, calc.divide(10, -2));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад IllegalArgumentException шидэнэ")
    void divideByZeroThrows() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("divide: 0-ийг 0-д хуваахад ч IllegalArgumentException шидэнэ")
    void divideZeroByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(0, 0));
    }

    @Test
    @DisplayName("multiply: int-ийн хязгаараас хэтэрвэл үр дүн эргэж гарна (overflow)")
    void multiplyOverflowWrapsAround() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: Integer.MIN_VALUE / -1 нь overflow болж Integer.MIN_VALUE буцаана")
    void divideMinValueByMinusOneOverflows() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн тохиолдол")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2), 0.0001);
    }

    @Test
    @DisplayName("percentOf: бутархай хувь")
    void percentOfFraction() {
        assertEquals(12.5, calc.percentOf(25, 200), 0.0001);
    }

    @Test
    @DisplayName("percentOf: хуваагч 0 үед 0 буцаана")
    void percentOfZeroDivisor() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.0001);
    }
}
