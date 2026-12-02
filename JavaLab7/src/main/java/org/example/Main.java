package org.example;

import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Main {

    public static void main(String[] args) {
        String input = "abc hello demo 1389 java aab flor абв xyz";
        String[] result = findAscendingCodeWords(input);

        System.out.println("Вхідний рядок: " + input);
        System.out.println("Результат: " + Arrays.toString(result));
    }

    public static String[] findAscendingCodeWords(String text) {
        if (text == null || text.isBlank()) {
            return new String[0];
        }

        // Функціональний інтерфейс Predicate із лямбда-виразом
        Predicate<String> isAscending = word ->
                IntStream.range(0, word.length() - 1)
                        .allMatch(i -> word.charAt(i) < word.charAt(i + 1));

        return Arrays.stream(text.trim().split("\\s+"))
                .filter(isAscending)
                .toArray(String[]::new);
    }
}