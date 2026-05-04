package com.example.billsplitter.service;

import com.example.billsplitter.model.Bill;
import com.example.billsplitter.model.Dish;
import com.example.billsplitter.model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * RESPONSIBILITY (Person 2):
 * Unit tests for BillSplitService.
 *
 * HOW UNIT TESTS WORK IN JAVA:
 * - @Test marks a method as a test case. JUnit will run it automatically.
 * - @BeforeEach runs before every @Test method — use it to set up shared state.
 * - assertEquals(expected, actual) checks that two values are equal.
 *   If they are not, the test fails with a helpful message.
 *
 * GOOD TESTING PRACTICE:
 * Each test should cover ONE specific scenario.
 * Name your tests so that a failure message is self-explanatory:
 * e.g., "splitBill_twoPersonOneDish_eachOwesHalf"
 *
 * WHY TEST AT ALL?
 * Tests let you verify your logic is correct without manually calling the API each time.
 * When you change code later, tests tell you immediately if something broke.
 */
class BillSplitServiceTest {

    // The class we are testing
    private BillSplitService service;

    @BeforeEach
    void setUp() {
        // TODO: Create a new instance of BillSplitService.
        //   Since BillSplitService has no dependencies, you can do:
        //   service = new BillSplitService();
    }

    @Test
    void splitBill_singleDishSharedByTwo_eachOwesHalf() {
        // TODO: Build a Bill with:
        //   - People: Alice, Bob
        //   - One dish: "Pizza", price 20.00, shared by Alice and Bob
        // Call service.splitBill(bill) and assert:
        //   - Alice owes 10.00
        //   - Bob owes 10.00
        //
        // HINT: Use new BigDecimal("10.00") for exact decimal comparisons.
        //   Never use new BigDecimal(10.0) — floating-point constructor is imprecise.
    }

    @Test
    void splitBill_twoDishesNotSharedEvenly_correctTotalsReturned() {
        // TODO: Build a Bill with:
        //   - People: Alice, Bob, Carol
        //   - Dish 1: "Salad", price 9.00, shared by Alice only
        //   - Dish 2: "Pizza", price 12.00, shared by Bob and Carol
        // Assert:
        //   - Alice owes 9.00
        //   - Bob owes 6.00
        //   - Carol owes 6.00
    }

    @Test
    void splitBill_dishPriceNotEvenlyDivisible_roundsCorrectly() {
        // TODO: Build a Bill where dividing a dish price does not result in a clean decimal.
        // Example: "Bread", price 10.00, shared by 3 people.
        // Each person's share is 3.33 (rounded from 3.333...).
        // Assert that each person owes 3.33 (BigDecimal with scale 2).
        //
        // NOTE: The sum of rounded values may differ from the original price by 0.01.
        // This is an accepted rounding behaviour for Phase 1.
        // We will address penny-rounding in a later phase.
    }

    @Test
    void splitBill_emptyDishList_allPeopleOweZero() {
        // TODO: Build a Bill with people but no dishes.
        // Assert that every person in the bill owes BigDecimal.ZERO (or 0.00).
    }
}
