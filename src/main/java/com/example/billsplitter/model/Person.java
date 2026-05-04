package com.example.billsplitter.model;

/**
 * RESPONSIBILITY (Person 1):
 * Represents a single person participating in a shared bill.
 * A person has a name that uniquely identifies them within a bill.
 *
 * This is a plain Java class (a "POJO" — Plain Old Java Object).
 * It is NOT a Spring-managed bean; Spring does not need to know about it.
 *
 * TEAM NOTE:
 * You will use this class inside Dish (to track who shared a dish)
 * and inside Bill (to track all participants).
 */
public class Person {

    // TODO: Add a field for the person's name (String)
    //       Think about what makes a person unique in a bill context.

    // TODO: Add a constructor that accepts a name.
    //       Spring will never call this — you will call it yourself in the mapper.

    // TODO: Add a getter for the name.
    //       Getters follow the pattern: public <Type> get<FieldName>()

    // TODO (optional stretch): Override equals() and hashCode() based on name,
    //       so that two Person objects with the same name are treated as equal.
    //       This matters when you use Person as a Map key later.
}
