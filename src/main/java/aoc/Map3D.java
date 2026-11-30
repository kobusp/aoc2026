package aoc;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/** Sparse 3D grid. */
public class Map3D<T> {
    private final Map<Vector3D<?>, T> cells = new HashMap<>();

    public void put(int x, int y, int z, T v) { cells.put(new Vector3D<>(x, y, z), v); }
    public T get(int x, int y, int z) { return cells.get(new Vector3D<>(x, y, z)); }
    public T getOrDefault(int x, int y, int z, T d) { return cells.getOrDefault(new Vector3D<>(x, y, z), d); }
    public boolean contains(int x, int y, int z) { return cells.containsKey(new Vector3D<>(x, y, z)); }
    public int size() { return cells.size(); }
    public Collection<T> values() { return cells.values(); }
    public Map<Vector3D<?>, T> cells() { return cells; }
}
