package de.factorizer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    private static FactorizerImpl instance;

    private FactorizerImpl() {}

    static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {
        Stream.of(args).forEach(arg -> {
            int n = Integer.parseInt(arg);
            List<Integer> factors = factorize(n);
            boolean isPrime = factors.size() == 1 && factors.get(0) == n;

            System.out.println(
                String.format(" - n=%d -> %s%s",
                    n,
                    factors,
                    isPrime ? " (prime number)" : ""
                )
            );
        });
    }

    @Override
    public List<Integer> factorize(Integer n) {

        // ------------------------------
        // IMPORTANT: Exception for negatives (needed for Aufgabe 10)
        // ------------------------------
        if (n < 0) {
            // The message must match your test expectation!
            throw new IllegalArgumentException("negative argument");
            // If your task demands "illegal negative parameter: n"
            // then change both sides (here AND in the test).
        }

        List<Integer> result = new ArrayList<>();
        int number = n;

        // Factorization logic
        for (int i = 2; i * i <= number; i++) {
            while (number % i == 0) {
                result.add(i);
                number /= i;
            }
        }

        if (number > 1) {
            result.add(number);
        }

        return result;
    }
}
