package org.com.dicedemo.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DiceNotationParser {
    private static final Pattern pattern = Pattern.compile("(?<num>\\d*)d(?<sides>\\d+)(?<mod>[+-]\\d+)?");

    public record DiceNotation(int numDice, int diceSides, int modifier) {}

    public static DiceNotation parse(String input) {
        Matcher matcher = pattern.matcher(input.replaceAll("\\s", ""));

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid dice notation. Example: 2d6+3");
        }

        int num = matcher.group("num").isEmpty() ? 1 : Integer.parseInt(matcher.group("num"));
        int sides = Integer.parseInt(matcher.group("sides"));
        int mod = matcher.group("mod") != null ? Integer.parseInt(matcher.group("mod")) : 0;

        return new DiceNotation(num, sides, mod);
    }
}
