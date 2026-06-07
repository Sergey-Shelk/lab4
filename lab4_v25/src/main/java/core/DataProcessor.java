package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DataProcessor {

    /**
     * Вариант 25: Находит пропущенные числа в диапазоне от min до max.
     * Пример: { 4, 7, 1, 9, 3 } → [2, 5, 6, 8] (диапазон 1-9)
     */
    public static List<Integer> processData(List<Integer> list) {
        if (list == null || list.isEmpty()) return new ArrayList<>();

        int min = Collections.min(list);
        int max = Collections.max(list);

        Set<Integer> existing = new HashSet<>(list);
        List<Integer> missing = new ArrayList<>();

        for (int i = min; i <= max; i++) {
            if (!existing.contains(i)) {
                missing.add(i);
            }
        }

        return missing;
    }

    public static List<String> processPipeline(String[] inputLines) {
        List<Integer> numbers = new ArrayList<>();
        for (String line : inputLines) {
            try {
                numbers.add(Integer.parseInt(line.trim()));
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: не число - " + line);
            }
        }

        List<Integer> result = processData(numbers);

        List<String> output = new ArrayList<>();
        for (Integer num : result) {
            output.add(String.valueOf(num));
        }
        return output;
    }
}
