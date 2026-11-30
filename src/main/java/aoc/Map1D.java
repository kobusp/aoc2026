package aoc;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/** Sparse 1D grid. */
public class Map1D<T> {
    private final Map<Vector1D<?>, T> cells = new HashMap<>();

    public void put(int x, T v) { cells.put(new Vector1D<>(x), v); }
    public T get(int x) { return cells.get(new Vector1D<>(x)); }
    public T getOrDefault(int x, T d) { return cells.getOrDefault(new Vector1D<>(x), d); }
    public boolean contains(int x) { return cells.containsKey(new Vector1D<>(x)); }
    public int size() { return cells.size(); }
    public Collection<T> values() { return cells.values(); }
    public Map<Vector1D<?>, T> cells() { return cells; }
}
