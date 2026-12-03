package org.example;

public class Util {

    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            String part1 = words[i].substring(0,1).toUpperCase();
            String part2 = words[i].substring(1).toLowerCase();
            result += part1 + part2 + " ";
        }

        return result.trim();
    }
}
