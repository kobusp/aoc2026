package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Base class for each day's solution. Subclass it, implement {@link #part1} and {@link #part2},
 * optionally override {@link #sampleAnswer1()} / {@link #sampleAnswer2()}, and call {@link #run()} from main.
 *
 * <p>Input files (under {@code inputs/dayN/}, git-ignored):
 * <ul>
 *   <li>{@code sample.txt} - paste the sample text from the puzzle page (or call {@link #importSample(String)})</li>
 *   <li>{@code input.txt} - downloaded from adventofcode.com on first use, using the session cookie in the
 *       {@code AOC_SESSION} environment variable (or a file {@code .aoc-session})</li>
 * </ul>
 * A sample or real input may also ship as a classpath resource under {@code /dayN/}.
 */
public abstract class AocRunner {
    public static final int YEAR = 2026;
    private static final Path INPUT_ROOT = Path.of("inputs");

    private final int day;

    protected AocRunner(int day) { this.day = day; }

    protected abstract Object part1(List<String> input);

    protected abstract Object part2(List<String> input);

    /** Expected result of part 1 for the sample, or null to skip validation. */
    protected Object sampleAnswer1() { return null; }

    /** Expected result of part 2 for the sample, or null to skip validation. */
    protected Object sampleAnswer2() { return null; }

    // ---------------------------------------------------------------- running

    /** Validates both parts against the sample; if they pass, runs them on the real input. */
    public void run() {
        if (!test()) {
            System.out.println("Sample validation failed; not running real input.");
            return;
        }
        List<String> input = loadInput();
        System.out.println("Day " + day + " part 1: " + part1(input));
        System.out.println("Day " + day + " part 2: " + part2(input));
    }

    /** Runs both parts against the sample data and compares with the expected answers. */
    public boolean test() {
        List<String> sample = loadSample();
        boolean ok = check("part 1", part1(sample), sampleAnswer1());
        ok &= check("part 2", part2(sample), sampleAnswer2());
        return ok;
    }

    private boolean check(String name, Object actual, Object expected) {
        if (expected == null) {
            System.out.println("Sample " + name + ": " + actual + " (no expected answer set)");
            return true;
        }
        boolean ok = String.valueOf(expected).equals(String.valueOf(actual));
        System.out.println("Sample " + name + ": " + (ok ? "PASS " : "FAIL ")
                + "expected=" + expected + " actual=" + actual);
        return ok;
    }

    // ---------------------------------------------------------------- importing

    private Path dayDir() { return INPUT_ROOT.resolve("day" + day); }

    /** Saves pasted sample text (as shown on the puzzle page) to {@code inputs/dayN/sample.txt}. */
    public void importSample(String text) {
        write(dayDir().resolve("sample.txt"), text);
    }

    public List<String> loadSample() {
        Path p = dayDir().resolve("sample.txt");
        if (Files.exists(p)) return readLines(p);
        List<String> resource = readResource("sample.txt");
        if (resource != null) return resource;
        throw new IllegalStateException("No sample found. Put it in " + p + " or call importSample(text).");
    }

    /** Reads the real input from the cache or classpath, downloading it if neither exists. */
    public List<String> loadInput() {
        Path p = dayDir().resolve("input.txt");
        if (Files.exists(p)) return readLines(p);
        List<String> resource = readResource("input.txt");
        if (resource != null) return resource;
        write(p, download());
        return readLines(p);
    }

    private List<String> readResource(String name) {
        try (var in = AocRunner.class.getResourceAsStream("/day" + day + "/" + name)) {
            return in == null ? null : text(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String download() {
        String session = System.getenv("AOC_SESSION");
        try {
            if ((session == null || session.isBlank()) && Files.exists(Path.of(".aoc-session")))
                session = Files.readString(Path.of(".aoc-session")).trim();
            if (session == null || session.isBlank())
                throw new IllegalStateException("Set AOC_SESSION (or create .aoc-session) to download input.");
            HttpRequest req = HttpRequest.newBuilder(
                            URI.create("https://adventofcode.com/" + YEAR + "/day/" + day + "/input"))
                    .header("Cookie", "session=" + session.trim())
                    .header("User-Agent", "github.com/kobusp/aoc2026")
                    .build();
            HttpClient client = HttpClient.newBuilder()
                    .proxy(ProxySelector.of(new InetSocketAddress("localhost", 3128)))
                    .build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200)
                throw new IllegalStateException("Download failed, HTTP " + res.statusCode());
            return res.body();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    private static void write(Path p, String content) {
        try {
            Files.createDirectories(p.getParent());
            Files.writeString(p, content);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static List<String> readLines(Path p) {
        try {
            return text(Files.readString(p));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // ---------------------------------------------------------------- string helpers

    /** Splits text into lines, dropping trailing blank lines. */
    public static List<String> text(String s) {
        List<String> lines = new ArrayList<>(Arrays.asList(s.split("\\R", -1)));
        while (!lines.isEmpty() && lines.get(lines.size() - 1).isBlank()) lines.remove(lines.size() - 1);
        return lines;
    }

    /** Splits lines into blocks separated by blank lines. */
    public static List<List<String>> blocks(List<String> lines) {
        List<List<String>> out = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        for (String l : lines) {
            if (l.isBlank()) {
                if (!cur.isEmpty()) out.add(cur);
                cur = new ArrayList<>();
            } else cur.add(l);
        }
        if (!cur.isEmpty()) out.add(cur);
        return out;
    }

    /** Splits on whitespace. */
    public static String[] words(String s) { return s.trim().split("\\s+"); }

    /** Extracts all (possibly negative) integers in the string. */
    public static List<Long> longs(String s) {
        List<Long> out = new ArrayList<>();
        Matcher m = Pattern.compile("-?\\d+").matcher(s);
        while (m.find()) out.add(Long.parseLong(m.group()));
        return out;
    }

    public static List<Integer> ints(String s) {
        return longs(s).stream().map(Long::intValue).toList();
    }

    /** Converts lines to a 2D character grid. */
    public static Map2D<Character> grid(List<String> lines) { return Map2D.fromLines(lines); }
}
