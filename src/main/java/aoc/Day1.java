package aoc;

import java.util.List;

/** Example solution: sums the numbers in the input. Copy this class for each new day. */
public class Day1 extends AocRunner {
    public Day1() { super(1); }

    @Override protected Object part1(List<String> input) {
        return input.stream().flatMap(l -> ints(l).stream()).mapToInt(i -> i).sum();
    }

    @Override protected Object part2(List<String> input) {
        return input.stream().flatMap(l -> ints(l).stream()).mapToInt(i -> i).max().orElse(0);
    }

    @Override protected Object sampleAnswer1() { return 10; }
    @Override protected Object sampleAnswer2() { return 4; }

    public static void main(String[] args) { new Day1().run(); }
}
