package TCS;

import java.util.*;

public class frequencysorting {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array as comma-separated values
        String input = sc.nextLine();

        // Read K
        int k = Integer.parseInt(sc.nextLine().trim());

        String[] values = input.split(",");

        int[] arr = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            arr[i] = Integer.parseInt(values[i].trim());
        }

        // 1. Count frequency
        Map<Integer, Integer> frequency = new HashMap<>();

        // 2. Store first occurrence index
        Map<Integer, Integer> firstIndex = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            frequency.put(
                arr[i],
                frequency.getOrDefault(arr[i], 0) + 1
            );

            firstIndex.putIfAbsent(arr[i], i);
        }

        // 3. Get unique scores
        List<Integer> scores = new ArrayList<>(frequency.keySet());

        // 4. Sort
        scores.sort((a, b) -> {

            // Higher frequency first
            int freqCompare =
                    Integer.compare(frequency.get(b), frequency.get(a));

            if (freqCompare != 0) {
                return freqCompare;
            }

            // If frequency is same,
            // earlier appearance comes first
            return Integer.compare(firstIndex.get(a), firstIndex.get(b));
        });

        // 5. Print first K scores
        for (int i = 0; i < Math.min(k, scores.size()); i++) {
            System.out.print(scores.get(i) + " ");
        }

        sc.close();
    }
}