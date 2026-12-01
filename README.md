# aoc2026
Advent of Code 2026 – a small Java (17, Maven) framework.

## Usage
1. Create `src/main/java/aoc/DayN.java`, extending `AocRunner` (see `Day1`): implement `part1`/`part2`
   and optionally `sampleAnswer1()`/`sampleAnswer2()`.
2. **Sample data**: paste the puzzle text into `inputs/dayN/sample.txt`, or call `importSample("...")`.
   (A classpath resource `src/main/resources/dayN/sample.txt` also works.)
3. **Real input**: reads `inputs/dayN/input.txt` or a classpath resource at
   `src/main/resources/dayN/input.txt` if present. Otherwise, it downloads the input through the local proxy
   at `localhost:3128` and caches it in `inputs/dayN/input.txt`, using your session cookie in env var
   `AOC_SESSION` (or a `.aoc-session` file). The cache and session file are git-ignored.
4. Run `mvn -q compile exec:java -Dexec.mainClass=aoc.Day1`, or `java -cp target/classes aoc.Day1` after `mvn compile`.
   `run()` first validates against the sample answers and only then runs the real input; `test()` does just the sample.

## Helpers
- `AocRunner`: `text`, `blocks`, `words`, `ints`, `longs`, `grid`.
- `Vector1D/2D/3D<T>`: coordinates with an optional payload, `add`, `subtract`, `scale`, `manhattan`.
  Equality uses coordinates only.
- `Map1D/2D/3D<T>`: sparse grids; `Map2D.fromLines` parses text grids.
