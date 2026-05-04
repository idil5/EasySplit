package com.example.billsplitter.dto;

import java.util.List;

/**
 * RESPONSIBILITY (Person 3):
 * Represents the full HTTP response body returned after splitting a bill.
 *
 * Example JSON this produces:
 * {
 *   "totals": [
 *     { "name": "Alice", "amountOwed": "10.25" },
 *     { "name": "Bob",   "amountOwed": "8.75"  },
 *     { "name": "Carol", "amountOwed": "11.00" }
 *   ]
 * }
 *
 * TEAM NOTE:
 * The mapper builds this object from the Map<String, BigDecimal> that the service returns.
 * The controller then returns this object, and Spring serializes it to JSON automatically.
 */
public class BillResultDto {

    // TODO: Add a field for the list of person totals (List<PersonTotalDto>)

    // TODO: Add a constructor that accepts the list.

    // TODO: Add a getter for the list.
}
