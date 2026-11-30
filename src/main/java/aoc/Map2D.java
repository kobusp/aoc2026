package aoc;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** Sparse 2D grid; x is the column, y is the row. */
public class Map2D<T> {
    private final Map<Vector2D<?>, T> cells = new HashMap<>();

    /** Builds a grid from text lines, converting each character with {@code f}. */
    public static <T> Map2D<T> fromLines(List<String> lines, Function<Character, T> f) {
        Map2D<T> m = new Map2D<>();
        for (int y = 0; y < lines.size(); y++)
            for (int x = 0; x < lines.get(y).length(); x++)
                m.put(x, y, f.apply(lines.get(y).charAt(x)));
        return m;
    }

    public static Map2D<Character> fromLines(List<String> lines) { return fromLines(lines, c -> c); }

    public void put(int x, int y, T v) { cells.put(new Vector2D<>(x, y), v); }
    public T get(int x, int y) { return cells.get(new Vector2D<>(x, y)); }
    public T getOrDefault(int x, int y, T d) { return cells.getOrDefault(new Vector2D<>(x, y), d); }
    public boolean contains(int x, int y) { return cells.containsKey(new Vector2D<>(x, y)); }
    public int size() { return cells.size(); }
    public Collection<T> values() { return cells.values(); }
    public Map<Vector2D<?>, T> cells() { return cells; }

    public int minX() { return cells.keySet().stream().mapToInt(v -> v.x).min().orElse(0); }
    public int maxX() { return cells.keySet().stream().mapToInt(v -> v.x).max().orElse(0); }
    public int minY() { return cells.keySet().stream().mapToInt(v -> v.y).min().orElse(0); }
    public int maxY() { return cells.keySet().stream().mapToInt(v -> v.y).max().orElse(0); }

    public long count(T v) { return cells.values().stream().filter(c -> c.equals(v)).count(); }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int y = minY(); y <= maxY(); y++) {
            for (int x = minX(); x <= maxX(); x++) {
                T v = get(x, y);
                sb.append(v == null ? ' ' : v);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
