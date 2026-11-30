package aoc;

import java.util.Objects;

/** A 3D point carrying an optional payload. Equality and hashing use coordinates only. */
public class Vector3D<T> {
    public final int x, y, z;
    public final T value;

    public Vector3D(int x, int y, int z) { this(x, y, z, null); }
    public Vector3D(int x, int y, int z, T value) { this.x = x; this.y = y; this.z = z; this.value = value; }

    public Vector3D<T> add(Vector3D<?> o) { return new Vector3D<>(x + o.x, y + o.y, z + o.z, value); }
    public Vector3D<T> subtract(Vector3D<?> o) { return new Vector3D<>(x - o.x, y - o.y, z - o.z, value); }
    public Vector3D<T> scale(int k) { return new Vector3D<>(x * k, y * k, z * k, value); }
    public int manhattan(Vector3D<?> o) { return Math.abs(x - o.x) + Math.abs(y - o.y) + Math.abs(z - o.z); }
    public <U> Vector3D<U> withValue(U v) { return new Vector3D<>(x, y, z, v); }

    @Override public boolean equals(Object o) { return o instanceof Vector3D<?> v && v.x == x && v.y == y && v.z == z; }
    @Override public int hashCode() { return Objects.hash(x, y, z); }
    @Override public String toString() { return "(" + x + "," + y + "," + z + ")" + (value == null ? "" : "=" + value); }
}
