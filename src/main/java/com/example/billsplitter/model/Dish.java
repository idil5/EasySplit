package com.example.billsplitter.model;

import java.math.BigDecimal;
import java.util.List;

/**
 * RESPONSIBILITY (Person 1):
 * Represents a single dish on the bill.
 * A dish has a name, a total price, and a list of people who shared it.
 *
 * IMPORTANT — Money Rule:
 * Always use BigDecimal (never double or float) for prices.
 * Floating-point types like double cannot represent all decimal values exactly,
 * which causes rounding errors when dealing with money.
 * Example of what can go wrong: 0.1 + 0.2 == 0.30000000000000004 with double.
 *
 * TEAM NOTE:
 * The service will use the price and the list of sharers to calculate
 * how much each person owes for this dish.
 */
public class Dish {

    // TODO: Add a field for the dish name (String)

    // TODO: Add a field for the total price of the dish (BigDecimal)
    //       Import: java.math.BigDecimal

    // TODO: Add a field for the list of people who shared this dish (List<Person>)
    //       Import: java.util.List

    // TODO: Add a constructor that accepts all three fields.

    // TODO: Add getters for all fields.

    // HINT: To split this dish equally, you will later divide price by sharers.size().
    //       Use BigDecimal.divide() with a RoundingMode to avoid ArithmeticException.
}
