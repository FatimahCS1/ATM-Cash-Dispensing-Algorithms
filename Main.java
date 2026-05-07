

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter withdrawal amount (SAR): ");
        int amount = input.nextInt();

        // ================= GREEDY =================
        long startGreedy = System.nanoTime();

        Map<Integer, Integer> greedyResult =
                GreedyAlgorithm.greedyWithdraw(amount);

        long endGreedy = System.nanoTime();

        System.out.println("\nGreedy Result:");
        System.out.println(greedyResult);
        System.out.println("Greedy Time: " + (endGreedy - startGreedy) + " ns");



        // ================= DP =================
        long startDP = System.nanoTime();

        Map<Integer, Integer> dpResult =
                DynamicProgramming.dpWithdraw(amount);

        long endDP = System.nanoTime();

        System.out.println("\nDP Result:");
        System.out.println(dpResult);
        System.out.println("DP Time: " + (endDP - startDP) + " ns");

        input.close();
    

        

    // ================= BRUTE FORCE =================
        long startBF = System.nanoTime();

        Map<Integer, Integer> bfResult =
                BruteForce.withdrawBruteForce(amount);

        long endBF = System.nanoTime();

        System.out.println("\nBrute Force Result:");
        System.out.println(bfResult);
        System.out.println("Brute Force Time: " + (endBF - startBF) + " ns");
}
}

