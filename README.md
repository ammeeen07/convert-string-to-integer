# String to Integer (atoi) (Java)

## Problem Description
Implement `myAtoi(String s)` to convert a string into a 32-bit signed integer.

The parsing rules are:
- Ignore leading whitespace.
- Read an optional sign (`+` or `-`).
- Parse consecutive numeric digits.
- Stop when a non-digit character is encountered.
- Clamp the result to the 32-bit signed integer range if overflow occurs.

Method signature:

```java
public int myAtoi(String s)
```

## Example Input / Output
**Example 1**

**Input:** `"42"`  
**Output:** `42`

**Example 2**

**Input:** `"   -42"`  
**Output:** `-42`

**Example 3**

**Input:** `"4193 with words"`  
**Output:** `4193`

**Example 4**

**Input:** `"words and 987"`  
**Output:** `0`

**Example 5**

**Input:** `"-91283472332"`  
**Output:** `-2147483648` (`Integer.MIN_VALUE` due to overflow)

## Approach Explanation (Step-by-Step Parsing Technique)
This solution simulates manual number parsing.

First, skip the leading spaces so parsing begins at the first meaningful character.  
Then detect whether the number is positive or negative by checking for `+` or `-`.

Once the sign is known, scan the string digit by digit and build the numeric result.  
Before adding a new digit, check whether multiplying the current result by `10` and appending the digit would exceed the `int` range.

If overflow would happen, return `Integer.MAX_VALUE` or `Integer.MIN_VALUE` immediately.  
Parsing stops as soon as a non-digit character appears.

## Algorithm Steps
1. If the input string is `null` or empty, return `0`.
2. Trim leading and trailing spaces.
3. If the trimmed string is empty, return `0`.
4. Initialize an index pointer and a `sign` variable with default value `1`.
5. If the current character is `'-'`, set `sign = -1`.
6. If the current character is `'+'` or `'-'`, move to the next character.
7. Initialize `result = 0`.
8. Traverse the string while the current character is a digit.
9. Convert the character to its numeric value using `ch - '0'`.
10. Check whether appending the digit would overflow the 32-bit signed integer range.
11. If overflow is detected, return `Integer.MAX_VALUE` or `Integer.MIN_VALUE`.
12. Otherwise, update `result = result * 10 + digit`.
13. Stop parsing when a non-digit character is reached.
14. Return `result * sign`.

## Code Implementation
```java
public int myAtoi(String s) {
    if (s == null) {
        return 0;
    }

    s = s.trim();
    if (s.isEmpty()) {
        return 0;
    }

    int index = 0;
    int sign = 1;
    int result = 0;

    if (s.charAt(index) == '+' || s.charAt(index) == '-') {
        sign = s.charAt(index) == '-' ? -1 : 1;
        index++;
    }

    while (index < s.length() && Character.isDigit(s.charAt(index))) {
        int digit = s.charAt(index) - '0';

        if (result > Integer.MAX_VALUE / 10 ||
            (result == Integer.MAX_VALUE / 10 && digit > 7)) {
            return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }

        result = result * 10 + digit;
        index++;
    }

    return result * sign;
}
```

## Time & Space Complexity
- **Time Complexity:** `O(n)`, where `n` is the length of the input string.
- **Space Complexity:** `O(1)`

## Edge Cases Considered
- `null` input -> return `0`
- Empty string `""` -> return `0`
- String with only spaces -> return `0`
- Positive sign only like `"+"` -> return `0`
- Negative sign only like `"-"` -> return `0`
- Input starting with letters like `"words and 987"` -> return `0`
- Digits followed by text like `"4193 with words"` -> parse valid prefix only
- Leading zeros like `"00000123"` -> return `123`
- Overflow above `Integer.MAX_VALUE` -> return `2147483647`
- Overflow below `Integer.MIN_VALUE` -> return `-2147483648`

## Follow-up Discussion
### How would you handle floating-point numbers?
You would need to allow one decimal point while parsing and decide whether the result should be a `double`, `float`, or truncated integer. The validation rules also become stricter because multiple decimal points or exponent notation may appear.

### What if the number exceeds long range?
Use `BigInteger` for arbitrary precision. If the problem still requires bounded output, parse into `BigInteger` and clamp or reject the value based on the required range.

### How would you implement this using regex?
You could first trim the string, then use a pattern like `^[+-]?\\d+` to extract the valid numeric prefix. After extraction, convert it carefully and still handle overflow explicitly.

### How does this compare to built-in parsing methods like `Integer.parseInt()`?
`Integer.parseInt()` expects a clean numeric string and throws `NumberFormatException` for invalid input or overflow. This `atoi` solution is more permissive because it skips leading spaces, stops at the first invalid character, and returns clamped bounds instead of throwing an exception.

## How to Build and Run (Maven Commands)
From this project directory:

```bash
# Compile
mvn clean compile

# Run tests
mvn test
```

If an executable entry point is added later, it can be run with:

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

## Project Structure Overview
```text
convert-string-to-integer/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── ... (solution classes)
    └── test/
        └── java/
            └── ... (unit tests)
```
