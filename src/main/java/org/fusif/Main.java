package org.fusif;


public class Main {
    static void main() {
        String result = GreedyBinaryPower.calculate(671);
        IO.println("GreedyBinaryPower | result = " + result);
        IO.println();

        long result2 = DivideEtImperaBinaryPower.power(2, 30);
        IO.println("DivideEtImperaBinaryPower | result = " + result2);
        IO.println();

        BacktrackingIntegerPartitioning.partition(12);
        IO.println();
    }
}
