import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringToIntegerAtoiTest {

    private final StringToIntegerAtoi stringToIntegerAtoi = new StringToIntegerAtoi();

    @Test
    @DisplayName("Should parse a plain positive number")
    void shouldParseAPlainPositiveNumber() {
        assertEquals(42, stringToIntegerAtoi.myAtoi("42"));
    }

    @Test
    @DisplayName("Should parse a negative number with leading spaces")
    void shouldParseANegativeNumberWithLeadingSpaces() {
        assertEquals(-42, stringToIntegerAtoi.myAtoi("   -42"));
    }

    @Test
    @DisplayName("Should stop parsing when trailing text begins")
    void shouldStopParsingWhenTrailingTextBegins() {
        assertEquals(4193, stringToIntegerAtoi.myAtoi("4193 with words"));
    }

    @Test
    @DisplayName("Should return zero when string starts with invalid text")
    void shouldReturnZeroWhenStringStartsWithInvalidText() {
        assertEquals(0, stringToIntegerAtoi.myAtoi("words and 987"));
    }

    @Test
    @DisplayName("Should clamp to integer minimum on negative overflow")
    void shouldClampToIntegerMinimumOnNegativeOverflow() {
        assertEquals(Integer.MIN_VALUE, stringToIntegerAtoi.myAtoi("-91283472332"));
    }

    @Test
    @DisplayName("Should clamp to integer maximum on positive overflow")
    void shouldClampToIntegerMaximumOnPositiveOverflow() {
        assertEquals(Integer.MAX_VALUE, stringToIntegerAtoi.myAtoi("91283472332"));
    }

    @Test
    @DisplayName("Should return zero for null input")
    void shouldReturnZeroForNullInput() {
        assertEquals(0, stringToIntegerAtoi.myAtoi(null));
    }

    @Test
    @DisplayName("Should return zero for empty string")
    void shouldReturnZeroForEmptyString() {
        assertEquals(0, stringToIntegerAtoi.myAtoi(""));
    }

    @Test
    @DisplayName("Should return zero for whitespace only input")
    void shouldReturnZeroForWhitespaceOnlyInput() {
        assertEquals(0, stringToIntegerAtoi.myAtoi("     "));
    }

    @Test
    @DisplayName("Should return zero when sign is not followed by digits")
    void shouldReturnZeroWhenSignIsNotFollowedByDigits() {
        assertEquals(0, stringToIntegerAtoi.myAtoi("+"));
    }

    @Test
    @DisplayName("Should ignore leading zeros")
    void shouldIgnoreLeadingZeros() {
        assertEquals(123, stringToIntegerAtoi.myAtoi("00000123"));
    }

    @Test
    @DisplayName("Should reject sign sequence with no immediate digits")
    void shouldRejectSignSequenceWithNoImmediateDigits() {
        assertEquals(0, stringToIntegerAtoi.myAtoi("+-12"));
    }

    @Test
    @DisplayName("Should parse integer minimum exactly")
    void shouldParseIntegerMinimumExactly() {
        assertEquals(Integer.MIN_VALUE, stringToIntegerAtoi.myAtoi("-2147483648"));
    }

    @Test
    @DisplayName("Should parse integer maximum exactly")
    void shouldParseIntegerMaximumExactly() {
        assertEquals(Integer.MAX_VALUE, stringToIntegerAtoi.myAtoi("2147483647"));
    }
}
