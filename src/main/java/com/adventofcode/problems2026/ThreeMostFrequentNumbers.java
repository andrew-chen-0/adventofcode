package com.adventofcode.problems2026;

import com.adventofcode.problems.AdventOfCode;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ThreeMostFrequentNumbers extends AdventOfCode {

    public ThreeMostFrequentNumbers(String filename, boolean useExample) {
        super(filename, useExample);
    }

    private List<Integer> LoadTextFile() {
        try (InputStream in = ReadFile()) {
            if (in == null) throw new FileNotFoundException("Resource not found");

            var content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            return Arrays.stream(content.split("\n")).map(Integer::parseInt).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static class NumberAndFrequency{
        int key;
        int frequency;
        NumberAndFrequency() {

        }
        NumberAndFrequency(int key) {
            this.key = key;
            this.frequency = 1;
        }
        void increment() {
            frequency++;
        }
    }

    @Override
    public Number solvePart1() {
        List<Integer> ids = LoadTextFile();
        int number_of_ids = 3;
        PriorityQueue<NumberAndFrequency> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> a.frequency));
        HashMap<Integer, NumberAndFrequency>  numberAndFrequencyHashMap = new HashMap<>();
        HashSet<NumberAndFrequency> topValues = new HashSet<>();

        for(var id : ids) {
            if (numberAndFrequencyHashMap.containsKey(id)) {
                var value = numberAndFrequencyHashMap.get(id);
                value.increment();
                if (!topValues.contains(value) && value.frequency > priorityQueue.peek().frequency) {
                    topValues.remove(priorityQueue.poll());
                    priorityQueue.add(value);
                    topValues.add(value);
                }
            } else {
                var new_value = new NumberAndFrequency(id);
                numberAndFrequencyHashMap.put(id, new_value);
                if (number_of_ids >=  numberAndFrequencyHashMap.size()) {
                    priorityQueue.add(new_value);
                    topValues.add(new_value);
                }
            }
        }

        return null;
    }

    @Override
    public Number solvePart2() {
        return null;
    }
}
