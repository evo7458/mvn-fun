package de.factorizer;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FactorizerTests {

    private final Factorizer factorizer = Factorizer.getInstance();

    /**
     * Test regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
    @Order(100)
    void test100_factorize_regular_cases() {

        // 1 -> keine Primfaktoren
        assertEquals(List.of(), factorizer.factorize(1));

        assertEquals(List.of(2), factorizer.factorize(2));
        assertEquals(List.of(3), factorizer.factorize(3));
        assertEquals(List.of(2, 2), factorizer.factorize(4));
        assertEquals(List.of(3, 3, 3), factorizer.factorize(27));

        // 65536 = 2^16
        assertEquals(
            List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2),
            factorizer.factorize(65536)
        );

        // 10952347 -> [7, 23, 59, 1153]
        assertEquals(
            List.of(7, 23, 59, 1153),
            factorizer.factorize(10952347)
        );

        // 100000039 ist prim
        assertEquals(
            List.of(100000039),
            factorizer.factorize(100000039)
        );
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
    @Order(200)
    void test200_factorize_corner_cases() {

        // Definition für 0: hier leere Liste
        assertEquals(List.of(), factorizer.factorize(0));

        // 2147483646 = 2 * 3 * 3 * 7 * 11 * 31 * 151 * 331
        assertEquals(
            List.of(2, 3, 3, 7, 11, 31, 151, 331),
            factorizer.factorize(2147483646)
        );

        // 2147483647 (MAX_INT) ist prim
        assertEquals(
            List.of(2147483647),
            factorizer.factorize(2147483647)
        );
    }

    /**
     * Test invalid exception cases: n=-1, n=-10, n=-2147483648.
     * Method {@code factorize(int n)} shall throw
     * {@code IllegalArgumentException} with message: "negative argument".
     */
    @Test
    @Order(300)
    void test300_factorize_exception_cases() {

        Stream.of(-1, -10, Integer.MIN_VALUE).forEach(n -> {
            IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> factorizer.factorize(n),
                "factorize(" + n + ") should throw IllegalArgumentException"
            );

            // ggf. an deine Implementierung anpassen:
            // z.B. "illegal negative parameter: n"
            assertEquals("negative argument", ex.getMessage());
        });
    }
}
