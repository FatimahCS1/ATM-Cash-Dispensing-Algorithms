

import java.util.LinkedHashMap;
import java.util.Map;

public class BruteForce {

    static int[] notes = {500, 100, 50, 10, 5, 1};

    static Map<Integer, Integer> bestSolution;
    static int bestCount;

    // Start brute force search
    public static Map<Integer, Integer> withdrawBruteForce(int amount) {

        bestSolution = new LinkedHashMap<>();
        bestCount = Integer.MAX_VALUE;

        Map<Integer, Integer> current = new LinkedHashMap<>();
        for (int note : notes) {
            current.put(note, 0);
        }

        brute(amount, 0, current);

        return bestSolution;
    }

    // Recursive backtracking (brute force)
    private static void brute(int amount, int index, Map<Integer, Integer> current) {

        if (amount == 0) {

            int totalNotes = current.values()
                    .stream()
                    .mapToInt(i -> i)
                    .sum();

            if (totalNotes < bestCount) {
                bestCount = totalNotes;
                bestSolution = new LinkedHashMap<>(current);
            }
            return;
        }

        if (index == notes.length || amount < 0) return;

        int note = notes[index];
        int maxUse = amount / note;

        for (int count = 0; count <= maxUse; count++) {
            current.put(note, count);
            brute(amount - count * note, index + 1, current);
        }

        current.put(note, 0);
    }
}
