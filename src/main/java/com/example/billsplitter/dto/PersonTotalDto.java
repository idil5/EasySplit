package com.example.billsplitter.dto;

import java.math.BigDecimal;

/**
 * RESPONSIBILITY (Person 3):
 * Represents how much a single person owes, as it will appear in the HTTP response.
 *
 * Example JSON output this maps to:
 * { "name": "Alice", "amountOwed": "10.25" }
 *
 * This is used inside BillResultDto to build the full response list.
 *
 * TEAM NOTE:
 * Jackson converts Java objects → JSON (serialization) when a controller method returns them.
 * For serialization, Jackson only needs getters (no setters required).
 */
public class PersonTotalDto {

    // TODO: Add a field for the person's name (String)

    // TODO: Add a field for the amount they owe (BigDecimal)

    // TODO: Add a constructor that accepts both fields.
    //       The mapper will call this constructor to build the response.

    // TODO: Add getters for both fields.
}
