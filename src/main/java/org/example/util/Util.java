package org.example.util;

public class Util {

    /**
     * turns a word into title case format
     * @param str the word wanting to be turned into title case
     * @return the word in title case form
     */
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
