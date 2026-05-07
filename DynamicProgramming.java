

import java.util.LinkedHashMap;
import java.util.Map;

public class DynamicProgramming {

    // DP solution for minimum banknotes
    public static Map<Integer, Integer> dpWithdraw(int amount) {

        int[] notes = {500, 100, 50, 10, 5, 1};

        int[] dp = new int[amount + 1];
        int INF = Integer.MAX_VALUE;

        dp[0] = 0;

        // Initialize dp array
        for (int i = 1; i <= amount; i++) {
            dp[i] = INF;
        }

        // Build solution
        for (int i = 1; i <= amount; i++) {
            for (int note : notes) {

                if (i - note >= 0 && dp[i - note] != INF) {
                    dp[i] = Math.min(dp[i], dp[i - note] + 1);
                }
            }
        }

        // Reconstruct solution
        Map<Integer, Integer> result = new LinkedHashMap<>();
        int a = amount;

        while (a > 0) {
            for (int note : notes) {

                if (a - note >= 0 && dp[a] == dp[a - note] + 1) {
                    result.put(note, result.getOrDefault(note, 0) + 1);
                    a -= note;
                    break;
                }
            }
        }

        return result;
    }
}
