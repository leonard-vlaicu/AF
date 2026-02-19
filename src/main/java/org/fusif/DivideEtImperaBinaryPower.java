package org.fusif;

public class DivideEtImperaBinaryPower {
    private static int stepsCounter = 0;
    /**
     *  Calculeza rezultatul {@code x^number} prin metoda Divide-Et-Impera
     *
     * <p><b>Problema:</b>
     * Sa se calculeze rezultatul {@code x^number} prin metoda Divide-Et-Impera eficient</p>
     *
     * <p><b>Solutie:</b></p>
     * <p>Reducem exponentul la jumatate, recursiv, la fiecare pas. Rezultatul este apoi calculat ca patratul lui {@code x^(number/2)}.</p>
     * <p>Daca exponentul este impar, multiplicam inca o data cu {@code x}</p>
     *
     * <p><b>Complexitate:</b></p>
     * <p>Timp: O(log n), unde n este {@code number}</p>
     * <p>Memorie: O(log n)</p>
     *
     * @param x baza
     * @param number exponentul
     * @return
     */
    public static long power(long x, int number) {
        stepsCounter += 1;

        if (number == 0) {
            IO.println("DivideEtImperaBinaryPower | Finished in " + stepsCounter + " steps");

            return 1;
        }

        long halfPower = power(x, number / 2);
        long square = halfPower * halfPower;

        if (number % 2 == 0) {
            return square;
        } else {
            return x * square;
        }
    }
}
