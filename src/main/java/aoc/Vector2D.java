package aoc;

import java.util.List;
import java.util.Objects;

/** A 2D point carrying an optional payload. Equality and hashing use coordinates only. */
public class Vector2D<T> {
    public static final List<Vector2D<?>> NEIGHBOURS4 = List.of(
            new Vector2D<>(0, -1), new Vector2D<>(1, 0), new Vector2D<>(0, 1), new Vector2D<>(-1, 0));

    public final int x, y;
    public final T value;

    public Vector2D(int x, int y) { this(x, y, null); }
    public Vector2D(int x, int y, T value) { this.x = x; this.y = y; this.value = value; }

    public Vector2D<T> add(Vector2D<?> o) { return new Vector2D<>(x + o.x, y + o.y, value); }
    public Vector2D<T> subtract(Vector2D<?> o) { return new Vector2D<>(x - o.x, y - o.y, value); }
    public Vector2D<T> scale(int k) { return new Vector2D<>(x * k, y * k, value); }
    public int manhattan(Vector2D<?> o) { return Math.abs(x - o.x) + Math.abs(y - o.y); }
    public <U> Vector2D<U> withValue(U v) { return new Vector2D<>(x, y, v); }

    @Override public boolean equals(Object o) { return o instanceof Vector2D<?> v && v.x == x && v.y == y; }
    @Override public int hashCode() { return Objects.hash(x, y); }
    @Override public String toString() { return "(" + x + "," + y + ")" + (value == null ? "" : "=" + value); }
}
