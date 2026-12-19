package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>add, subtract нь эхлэлийн кодоор бэлэн байсан.
 * PR #1-ээр multiply, divide-ыг тесттэй нь хамт нэмсэн.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Хоёр тооны үржвэр.
     *
     * <p>add, subtract-ын адил {@code int}-ийн хязгаараас хэтэрвэл (overflow) exception шидэхгүй,
     * үр дүн нь "эргэж" (wrap around) гарна.</p>
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Хоёр бүхэл тооны хуваалт (бутархай хэсгийг 0 руу тайрна: 7 / 2 = 3, -7 / 2 = -3).
     *
     * <p>Цорын ганц overflow тохиолдол: {@code divide(Integer.MIN_VALUE, -1)} нь 2^31 биш
     * {@code Integer.MIN_VALUE}-г буцаана (add, subtract, multiply-ийн адил exception шидэхгүй).</p>
     *
     * @param a хуваагдагч
     * @param b хуваагч, 0 байж болохгүй
     * @return a / b
     * @throws IllegalArgumentException b == 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
