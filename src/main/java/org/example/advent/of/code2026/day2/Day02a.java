package org.example.advent.of.code2026.day2;

import java.util.Map;

public class Day02a {
    public static final Map<Character,Integer> locationMap =  Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5
    );
    public static final String input = "obbvb";
    public int distance () {
        int location = 0;
        int distance = 0;
        for (int i = 0; i < input.length(); i++) {
            int newLocation = locationMap.get(input.charAt(i));
            if (newLocation <= location) {
                distance += 6;
            }
            distance += (newLocation - location);
            location = newLocation;
        }
        return distance;
    }
}
