package com.mycompany.app;

import java.util.List;

/**
 * Interface of a singleton component that factorizes numbers
 * into prime factors.
 */
public interface Factorizer {

    void run(String[] args);

    List<Integer> factorize(Integer n);

    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}
