package com.adventofcode.problems2026;

import com.adventofcode.problems.AdventOfCode;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

// https://adventofcode.com/2026/day/2
public class RobotDistanceProblem extends AdventOfCode {

    public RobotDistanceProblem(String filename, boolean useExample) {
        super(filename, useExample);
    }

    private byte[] LoadTextFile() {
        try (InputStream in = ReadFile()) {
            if (in == null) throw new FileNotFoundException("Resource not found");

            return in.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    List<Character> robotStationIndex = List.of('r', 'o', 'y', 'g', 'b', 'v');

    @Override
    public Number solvePart1() {
        byte[] path = LoadTextFile();
        return calculateLength(path);
    }

    private int calculateLength(byte[] path) {
        int length = 0;
        char curr = 'r';
        HashMap<Character, Integer> robotStationPosition = new HashMap<>();
        for (int i = 0; i < robotStationIndex.size(); i++) {
            robotStationPosition.put(robotStationIndex.get(i), i);
        }
        for (int i = 0; i < path.length; i++) {
            char newChar = (char) path[i];
            int count = robotStationPosition.get(newChar) - robotStationPosition.get(curr);
            count = count < 1 ? count + 6 : count;
            length += count;
            curr = newChar;
        }
        return length;
    }

    // To optimize the existing pattern from "vrvbvg could be rearranged into rvvvbg"
    // Do a frequency count like r = 1, v = 3, b = 6 the values for these are (count - 1) * 6
    // We need to then construct the sequence for the inbetween sequences  for example count of "rvbg"
    @Override
    public Number solvePart2() {
        byte[] path = LoadTextFile();
        HashMap<Character, Integer> characterToFrequency = new HashMap<>();
        for(var newChar : path) {
            if (characterToFrequency.containsKey((char) newChar)) {
                characterToFrequency.put((char) newChar, characterToFrequency.get((char) newChar) + 1);
            } else {
                characterToFrequency.put((char) newChar, 1);
            }
        }
        characterToFrequency.put('r', characterToFrequency.get('r') + 1);

        int length = characterToFrequency.values().stream().map(v -> (v - 1) * 6).reduce(0, Integer::sum);
        var orderlist = new LinkedList<>(robotStationIndex);
        orderlist.pollFirst(); // Push the first to the last

        int currentItr = robotStationIndex.size() - 1;
        while (!orderlist.isEmpty()) {
            var lastChar = orderlist.pollLast();
            if (characterToFrequency.containsKey(lastChar)) {
                length += currentItr;
                currentItr = robotStationIndex.size() - 1;
            } else {
                currentItr--;
            }
        }

        return length;
    }
}
