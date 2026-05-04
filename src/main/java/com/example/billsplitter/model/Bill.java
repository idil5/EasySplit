package com.example.billsplitter.model;

import java.util.List;

/**
 * RESPONSIBILITY (Person 1):
 * Represents a complete bill for a group meal.
 * A bill holds the full list of people at the table and every dish that was ordered.
 *
 * Think of this class as the "root" of your domain model.
 * The service receives a Bill object and uses it to calculate totals.
 *
 * TEAM NOTE:
 * This class is created by the mapper (BillMapper) when a request comes in.
 * The service then reads from it. No Spring annotations are needed here.
 */
public class Bill {

    // TODO: Add a field for the list of all people in this bill (List<Person>)

    // TODO: Add a field for the list of all dishes in this bill (List<Dish>)

    // TODO: Add a constructor that accepts both fields.

    // TODO: Add getters for both fields.

    // THINK ABOUT IT:
    // Should every person in the people list appear in at least one dish?
    // What happens if someone is listed but didn't share any dish?
    // You don't need to enforce this yet — just keep it in mind for Phase 2.
}
