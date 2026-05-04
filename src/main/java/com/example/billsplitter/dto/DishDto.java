package com.example.billsplitter.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * RESPONSIBILITY (Person 3):
 * DTO = Data Transfer Object.
 * This class represents a single dish as it arrives in the HTTP request body (JSON).
 *
 * Spring's Jackson library automatically converts JSON → Java objects (deserialization).
 * For this to work, Jackson needs either:
 *   a) a no-argument constructor + setters, OR
 *   b) a constructor annotated with @JsonCreator (more advanced)
 *
 * The simplest approach for beginners: use a no-arg constructor and setters.
 *
 * Example JSON this maps to:
 * {
 *   "name": "Margherita Pizza",
 *   "price": "12.50",
 *   "sharedBy": ["Alice", "Bob"]
 * }
 *
 * TEAM NOTE:
 * This is NOT your domain model. It only carries data from the outside world
 * into your application. The mapper converts it to a Dish model object.
 */
public class DishDto {

    // TODO: Add a field for the dish name (String)

    // TODO: Add a field for the price (BigDecimal)
    //       Tip: Jackson can parse a JSON string like "12.50" into a BigDecimal automatically.

    // TODO: Add a field for the list of names of people who shared this dish (List<String>)
    //       These are just names (String), not Person objects — the mapper will convert them.

    // TODO: Add a no-argument constructor (required by Jackson for deserialization).

    // TODO: Add getters and setters for all fields.
}
