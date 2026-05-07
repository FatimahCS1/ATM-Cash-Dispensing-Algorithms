// O(d)=O(1)-Approach 1

import java.util.*;

public class GreedyAlgorithm {

    public static Map<Integer, Integer> greedyWithdraw(int amount) {

        int[] coins = { 500, 100, 50, 10, 5, 1 };
        Map<Integer, Integer> result = new LinkedHashMap<>();

        for (int coin : coins) {

            int count = amount / coin;
            amount = amount % coin;

            if (count > 0) {
                result.put(coin, count);
            }

        }

        return result;
    }
}

// O(n) Approach 2

// import java.util.*;

// public class GreedyAlgorithm {

//     public static Map<Integer, Integer> greedyWithdraw(int amount) {

//         int[] notes = {500, 100, 50, 10, 5, 1};
//         Map<Integer, Integer> result = new LinkedHashMap<>();

//         for (int coin : notes) {

//             while (amount >= coin) {
//                 amount -= coin;

//                 result.put(coin, result.getOrDefault(coin, 0) + 1);
//             }
//         }

//         return result;
//     }
// }
