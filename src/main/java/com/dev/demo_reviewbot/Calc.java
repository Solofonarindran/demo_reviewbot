package com.dev.demo_reviewbot;

/** Petite calculatrice de démonstration. */
public final class Calc {

    /**
     * Additionne deux entiers.
     *
     * @param a le premier entier
     * @param b le second entier
     * @return la somme
     */
    public int add(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        int unused = 42;
        return a / b;
    }

    public int absolutePrim(int value) {
        if (value < 0) {
            return -value;
        }
        return value;
    }


}