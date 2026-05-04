package com.example.billsplitter.dto;

import java.util.List;

/**
 * RESPONSIBILITY (Person 3):
 * Represents the full JSON body that the client sends to POST /api/bills/split.
 *
 * Spring reads the HTTP request body and converts it into this object automatically
 * when the controller method is annotated with @RequestBody.
 *
 * Example JSON this maps to:
 * {
 *   "people": ["Alice", "Bob", "Carol"],
 *   "dishes": [
 *     { "name": "Pizza",  "price": "12.00", "sharedBy": ["Alice", "Bob"] },
 *     { "name": "Salad",  "price": "8.00",  "sharedBy": ["Carol"] },
 *     { "name": "Drinks", "price": "9.00",  "sharedBy": ["Alice", "Bob", "Carol"] }
 *   ]
 * }
 *
 * TEAM NOTE:
 * This object is the "front door" of your application.
 * It is passed to BillMapper.toModel() to be converted into a Bill domain object.
 */
public class BillRequest {

    // TODO: Add a field for the list of people's names (List<String>)
    //       These are plain names. The mapper turns them into Person objects.

    // TODO: Add a field for the list of dishes (List<DishDto>)

    // TODO: Add a no-argument constructor (required by Jackson).

    // TODO: Add getters and setters for all fields.
}
