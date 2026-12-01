package org.example.advent.of.code2026.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day1b {
    Path filePath = Paths.get("src/main/java/org/example/advent/of/code2026/day1/day1resource.txt");
    public  long productOfThreeLeastCommonIds() {
        try (Stream<String> lines = Files.lines(filePath)) {
            Map<Integer, Long> frequencies = lines
                    .map(Integer::valueOf)
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            Collectors.counting()
                    ));
            return frequencies.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue())
                    .limit(3)
                    .mapToLong(Map.Entry::getKey)
                    .reduce(1L, (a, b) -> a * b);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
