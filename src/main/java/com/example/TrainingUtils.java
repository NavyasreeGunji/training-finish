package com.example;

import java.util.*;
import java.util.stream.Collectors;

public class TrainingUtils {

    // Calculate the sum of all prime numbers up to n (inclusive)
    public static long sumPrimes(int n) {
        if (n < 2) return 0;
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false; isPrime[1] = false;
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        long sum = 0;
        for (int i = 2; i <= n; i++) if (isPrime[i]) sum += i;
        return sum;
    }

    // Convert string to title case
    public static String toTitleCase(String input) {
        if (input == null || input.isEmpty()) return input;
        StringBuilder sb = new StringBuilder(input.length());
        boolean space = true;
        for (char c : input.toCharArray()) {
            if (Character.isWhitespace(c)) {
                space = true;
                sb.append(c);
            } else {
                if (space) sb.append(Character.toUpperCase(c));
                else sb.append(Character.toLowerCase(c));
                space = false;
            }
        }
        return sb.toString();
    }

    // Group anagrams
    public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
