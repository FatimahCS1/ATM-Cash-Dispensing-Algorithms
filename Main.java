

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter withdrawal amount (SAR): ");
        int amount = input.nextInt();

        // We take input from the user, which is the amount.

        // ================= GREEDY =================
        
        long startGreedy = System.nanoTime();
         // save the current time in nanoseconds to measure speed
        
        Map<Integer, Integer> greedyResult =
                GreedyAlgorithm.greedyWithdraw(amount);
         // call the greedy method
        
        
        long endGreedy = System.nanoTime();
        //  save the time again after the method finishes
        
        System.out.println("\nGreedy Result:");
        System.out.println(greedyResult);
        System.out.println("Greedy Time: " + (endGreedy - startGreedy) + " ns");
         // print the result and the time taken (end - start)


        // ================= DP =================
        
        long startDP = System.nanoTime();
        // Start the timer
        
        Map<Integer, Integer> dpResult =
                DynamicProgramming.dpWithdraw(amount);
                     // call the dp method

        long endDP = System.nanoTime();
         // stop the timer
        
        System.out.println("\nDP Result:");
        System.out.println(dpResult);
        System.out.println("DP Time: " + (endDP - startDP) + " ns");
         // print dp results
        
        input.close();
        // close the scanner

        

    // ================= BRUTE FORCE =================
        long startBF = System.nanoTime();
               // Start the timer

        Map<Integer, Integer> bfResult =
                BruteForce.withdrawBruteForce(amount);
                               // call the bf method

        long endBF = System.nanoTime();
                  // stop the timer

        System.out.println("\nBrute Force Result:");
        System.out.println(bfResult);
        System.out.println("Brute Force Time: " + (endBF - startBF) + " ns");
                 // print bf results

}
}

