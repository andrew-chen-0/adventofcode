package com.adventofcode.problems2026;

import com.adventofcode.problems.AdventOfCode;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

// https://adventofcode.com/2026/day/1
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
        // Use a min-heap of set size to keep track of the most n common numbers
        // Additionally use a hashset to keep track of those numbers within the heap at O(1) time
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

        int result = 1;
        while(!priorityQueue.isEmpty()) {
            result = result * priorityQueue.poll().key;
        }
        return result;
    }

    @Override
    public Number solvePart2() {
        // Same code but invert the signs for the least common numbers
        List<Integer> ids = LoadTextFile();
        int number_of_ids = 3;
        PriorityQueue<NumberAndFrequency> priorityQueue = new PriorityQueue<>((a, b) -> a.frequency - b.frequency);
        HashMap<Integer, NumberAndFrequency>  numberAndFrequencyHashMap = new HashMap<>();

        for(var id : ids) {
            if (numberAndFrequencyHashMap.containsKey(id)) {
                var value = numberAndFrequencyHashMap.get(id);
                // Could be optimized to run heapify on the existing branch
                // Rather than removing and re-inserting
                priorityQueue.remove(value);
                value.increment();
                priorityQueue.add(value);
            } else {
                var new_value = new NumberAndFrequency(id);
                numberAndFrequencyHashMap.put(id, new_value);
                priorityQueue.add(new_value);
            }
        }

        int result = 1;
        for(int i = 0; i < number_of_ids; i++) {
            result = result * priorityQueue.poll().key;
        }
        return result;
    }
}
