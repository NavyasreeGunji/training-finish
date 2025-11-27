package com.example;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TrainingUtilsTest {

    @Test
    public void testSumPrimes() {
        assertEquals(17, TrainingUtils.sumPrimes(10)); // 2+3+5+7=17
        assertEquals(0, TrainingUtils.sumPrimes(1));
        assertEquals(2, TrainingUtils.sumPrimes(2));
        assertEquals(5, TrainingUtils.sumPrimes(3));
    }

    @Test
    public void testToTitleCase() {
        assertEquals("Hello World", TrainingUtils.toTitleCase("hello world"));
        assertEquals("Hello World", TrainingUtils.toTitleCase("hElLo wOrLd"));
        assertEquals("  Leading Space", TrainingUtils.toTitleCase("  leading space"));
        assertNull(TrainingUtils.toTitleCase(null));
    }

    @Test
    public void testGroupAnagrams() {
        String[] input = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> result = TrainingUtils.groupAnagrams(input);
        // Convert to set of sets for order-insensitive comparison
        Set<Set<String>> expected = new HashSet<>();
        expected.add(new HashSet<>(Arrays.asList("bat")));
        expected.add(new HashSet<>(Arrays.asList("nat","tan")));
        expected.add(new HashSet<>(Arrays.asList("ate","eat","tea")));

        Set<Set<String>> actual = new HashSet<>();
        for (List<String> group : result) actual.add(new HashSet<>(group));

        assertEquals(expected, actual);
    }
}
