/**
 * Utility class for converting a string to a 32-bit signed integer using atoi rules.
 */
public class StringToIntegerAtoi {

    /**
     * Converts the input string into an integer by parsing leading whitespace,
     * an optional sign, and consecutive digits while clamping overflow.
     *
     * @param s the input string
     * @return the parsed integer value, clamped to the int range when overflow occurs
     */
    public int myAtoi(String s) {
        if (s == null) {
            return 0;
        }

        int index = 0;
        int length = s.length();

        while (index < length && Character.isWhitespace(s.charAt(index))) {
            index++;
        }

        if (index == length) {
            return 0;
        }

        int sign = 1;
        char current = s.charAt(index);
        if (current == '+' || current == '-') {
            sign = current == '-' ? -1 : 1;
            index++;
        }

        int result = 0;

        while (index < length && Character.isDigit(s.charAt(index))) {
            int digit = s.charAt(index) - '0';

            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > (sign == 1 ? 7 : 8))) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            index++;
        }

        return result * sign;
    }
}
