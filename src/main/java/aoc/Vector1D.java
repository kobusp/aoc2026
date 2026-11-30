package aoc;

import java.util.Objects;

/** A 1D point carrying an optional payload. Equality and hashing use coordinates only. */
public class Vector1D<T> {
    public final int x;
    public final T value;

    public Vector1D(int x) { this(x, null); }
    public Vector1D(int x, T value) { this.x = x; this.value = value; }

    public Vector1D<T> add(Vector1D<?> o) { return new Vector1D<>(x + o.x, value); }
    public Vector1D<T> subtract(Vector1D<?> o) { return new Vector1D<>(x - o.x, value); }
    public Vector1D<T> scale(int k) { return new Vector1D<>(x * k, value); }
    public int manhattan(Vector1D<?> o) { return Math.abs(x - o.x); }
    public <U> Vector1D<U> withValue(U v) { return new Vector1D<>(x, v); }

    @Override public boolean equals(Object o) { return o instanceof Vector1D<?> v && v.x == x; }
    @Override public int hashCode() { return Objects.hash(x); }
    @Override public String toString() { return "(" + x + ")" + (value == null ? "" : "=" + value); }
}
