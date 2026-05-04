package com.example.billsplitter.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * RESPONSIBILITY (Person 2):
 * Utility class for safe BigDecimal arithmetic used with money.
 *
 * WHY THIS CLASS EXISTS:
 * BigDecimal.divide() throws an ArithmeticException if the result is a
 * non-terminating decimal (e.g., 10 / 3 = 3.333...) unless you specify
 * a scale and rounding mode. This utility enforces consistent rounding
 * in one place so the rest of the code stays clean.
 *
 * SCALE = number of decimal places. For money, we use 2 (e.g., 3.33).
 * ROUNDING_MODE = what to do with the extra digits. HALF_UP is standard
 * for financial calculations (e.g., 3.335 rounds to 3.34).
 *
 * This is a utility class — it should never be instantiated.
 * All methods are static so you call them as MoneyUtils.divide(...).
 */
public final class MoneyUtils {

    // The standard scale for monetary values (2 decimal places)
    public static final int MONEY_SCALE = 2;

    // The standard rounding mode for monetary calculations
    public static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    // Private constructor — prevents anyone from doing: new MoneyUtils()
    private MoneyUtils() {}

    /**
     * Divides a BigDecimal value by an integer divisor,
     * rounding to 2 decimal places using HALF_UP.
     *
     * Example: divide(new BigDecimal("10.00"), 3) → 3.33
     *
     * @param amount   the total amount to divide
     * @param divisor  the number of parts to split it into
     * @return the per-part amount, rounded to 2 decimal places
     *
     * TODO: Implement this method.
     *   Hint: Use amount.divide(BigDecimal.valueOf(divisor), MONEY_SCALE, ROUNDING_MODE)
     */
    public static BigDecimal divide(BigDecimal amount, int divisor) {
        // TODO: implement
        throw new UnsupportedOperationException("divide() is not yet implemented");
    }

    /**
     * Rounds a BigDecimal to 2 decimal places using HALF_UP.
     *
     * Example: round(new BigDecimal("3.456")) → 3.46
     *
     * @param amount the value to round
     * @return the rounded value
     *
     * TODO: Implement this method.
     *   Hint: Use amount.setScale(MONEY_SCALE, ROUNDING_MODE)
     */
    public static BigDecimal round(BigDecimal amount) {
        // TODO: implement
        throw new UnsupportedOperationException("round() is not yet implemented");
    }
}
