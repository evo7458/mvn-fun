package de.factorizer;

import java.util.List;

/**
 * Interface of a singleton component that factorizes numbers
 * into prime factors.
 */
public interface Factorizer {

    /**
     * Runs the application with the given command-line arguments.
     * <p>
     * Each argument is expected to be a decimal integer. For each argument,
     * the method factorizes the number and prints the result (including
     * an indicator whether the number is prime).
     * </p>
     *
     * @param args array of strings representing integer values
     * @throws NumberFormatException     if an argument is not a valid integer
     * @throws IllegalArgumentException  if a parsed value is negative
     */
    void run(String[] args);

    /**
     * Computes the prime factorization of the given number.
     * <p>
     * Special cases:
     * </p>
     * <ul>
     *     <li>{@code n < 0}: throws {@link IllegalArgumentException}</li>
     *     <li>{@code n == 0} or {@code n == 1}: returns an empty list</li>
     *     <li>For prime numbers, the list contains exactly {@code n}</li>
     * </ul>
     *
     * @param n the number to factorize
     * @return a list of prime factors in non-decreasing order
     * @throws IllegalArgumentException if {@code n} is negative
     */
    List<Integer> factorize(Integer n);

    /**
     * Returns the singleton instance of the {@code Factorizer}.
     *
     * @return the shared {@code Factorizer} instance
     */
    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}
