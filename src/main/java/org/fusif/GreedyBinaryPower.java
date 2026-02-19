package org.fusif;


public class GreedyBinaryPower {
    /**
     * <p>Converteste un numar intreg in reprezentarea binara folosind implementare greedy</p>
     *
     * <p><b>Problema:</b>
     * Fie un numar intreg {@code number}, sa i se afiseze reprezentarea in baza 2 fara a folosi functii de convertire Java</p>
     *
     * <p><b>Solutie:</b></p>
     * <p>1. Intai aflam cea mai mare putere ({@code exponent} la care putem ridica pe n, astfel  incat rezultatul sa fie mai mic ca {@code number}</p>
     * 2. Iteram de la puterea {@code exponent}, descrescator, scazand din {@code number} puterile lui doi de fiecare data
     * cand putem. Adaugam '1' la {@code result} cand conditia este adevarata, si '0' in caz opus.
     *
     * <p><b>Complexitate:</b></p>
     * <p>Timp: O(log n), unde n este {@code number}</p>
     * <p>Memorie: O(log n)</p>
     * @param number a non-negative integer to convert to binary
     * @return a string representing the binary form of {@code number}
     */
    public static String calculate(int number) {
        if (number == 0) {
            return "0";
        }

        int exponent = (int) (Math.log(number) / Math.log(2));
        StringBuilder result = new StringBuilder();

        for (int i = exponent; i >= 0; i--) {
            int twoPower = (int) Math.pow(2, i);

            if (number >= twoPower) {
                result.append("1");
                number -= twoPower;
            } else {
                result.append("0");
            }
        }

        return result.toString();
    }
}
