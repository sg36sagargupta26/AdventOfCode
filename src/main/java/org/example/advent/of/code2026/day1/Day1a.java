package org.example.advent.of.code2026.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day1a {
    Path filePath = Paths.get("src/main/java/org/example/advent/of/code2026/day1/day1resource.txt");
    public  long productOfThreeMostCommonIds() {
        try (Stream<String> lines = Files.lines(filePath)) {
            // 1. Stream file and count frequencies of unique IDs
            Map<Integer, Long> frequencies = lines
                    .map(Integer::valueOf)
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            Collectors.counting()
                    ));

            // 2. Find the top 3 entries by count and multiply their IDs
            return frequencies.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                    .limit(3)
                    .mapToLong(Map.Entry::getKey)
                    .reduce(1L, (a, b) -> a * b);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



}
