package aoc;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 extends AocRunner {
    public Day1() {
        super(1);
    }

    @Override
    protected Object part1(List<String> input) {
        return buildHistogram(input)
                .reversed()
                .subList(0, 3)
                .stream()
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }

    @Override
    protected Object part2(List<String> input) {
        return buildHistogram(input)
                .subList(0, 3)
                .stream()
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }

    private List<Map.Entry<Integer, Long>> buildHistogram(List<String> input) {
        return input
                .stream()
                .flatMap(l -> ints(l).stream())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .toList();
    }

    @Override
    protected Object sampleAnswer1() {
        return 186276;
    }

    @Override
    protected Object sampleAnswer2() {
        return 193050;
    }

    public static void main(String[] args) {
        new Day1().run();
    }
}
