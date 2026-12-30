# Java Algorithms Practice

Java implementations of sorting algorithms with file-based input validation (`1`–`1000`), error logging to `error.txt`, and comparison counters.

## Files
- `BubbleSort.java` — Bubble Sort with early termination ($O(n^2)$ worst/average, $O(n)$ best)
- `SelectionSort.java` — Selection Sort ( $O(n^2)$ )
- `.gitignore` — Excludes local `.txt` data/log files and IDE build artifacts

## Usage
Place `10000Numbers.txt` in the working directory before running either program. Invalid tokens or out-of-range numbers are written to `error.txt`.
