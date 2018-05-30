# Bit manipulation in Kotlin

XOR cancels paired values. Bit masks test and clear individual positions, and clearing the lowest set bit repeatedly counts all bits in an Int.

## Big O complexity

Single Number takes O(n) time. All other operations take O(1) time for a 32-bit Int. All use O(1) space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
4
```
