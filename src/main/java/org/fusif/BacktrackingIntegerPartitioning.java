package org.fusif;

import java.util.ArrayList;
import java.util.List;

public class BacktrackingIntegerPartitioning {
    /**
     * <p>Genereaza toate partitiile intregi ale unui numar intreg, prin backtracking</p>
     *
     * <p><b>Problema:</b>
     * Fie un numar intreg {@code number}, sa se afiseze toate modurile in care {@code number} poate fi afisat ca suma de
     * de numere intregi. Ordinea nu conteaza</p>
     *
     * <p><b>Solutie:</b></p>
     * <p> La fiecare apel recursiv, incercam sa adaugam {@code i} la partitia curenta, cat timp nu este mai mare decat {@code target}
     * Cand {@code target} devine 0, inseamna ca am gasit o lista valida, dupa care eliminam ultimul numar adaugat si verificam
     * restul combinatiilor (backtracking)
     * <p><b>Complexitate:</b></p>
     * <p>Timp: O(n * p(n)), unde n este {@code number}, iar p(N) este numarul de partitii diferite ale lui {@code n} - exponentiala</p>
     * <p>Memorie: O(n)</p>
     * @param number
     */
    public static void partition(int number) {
        findPartitions(number, number, new ArrayList<>());
    }

    public static void findPartitions(int target, int max, List<Integer> current) {
        if (target == 0) {
            System.out.println("BacktrackingIntegerPartitioning | " + current);
        }

        for (int i = max; i >= 1; i --) {
            if (i <= target) {
                current.add(i);
                findPartitions(target - i, i, current);
                current.removeLast();
            }
        }
    }
}
