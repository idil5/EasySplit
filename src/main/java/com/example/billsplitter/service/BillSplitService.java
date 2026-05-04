package com.example.billsplitter.service;

import com.example.billsplitter.model.Bill;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

/**
 * RESPONSIBILITY (Person 2):
 * Contains the core business logic for splitting a bill among people.
 *
 * This is the most important class in the application.
 * It takes a Bill (the full data model) and returns a Map where:
 *   - each KEY   is a person's name (String)
 *   - each VALUE is the total amount that person owes (BigDecimal)
 *
 * @Service tells Spring to manage this class as a "bean".
 * Spring will automatically create one instance and inject it into BillController.
 *
 * HOW THE MATH WORKS (high level — you implement the details):
 * For each dish:
 *   1. Find out how many people shared it.
 *   2. Divide the dish price equally among those people.
 *   3. Add each person's share to their running total in the result map.
 *
 * TEAM NOTE:
 * Use MoneyUtils.divide() and MoneyUtils.round() to handle BigDecimal arithmetic safely.
 * Never use double or float for money calculations.
 */
@Service
public class BillSplitService {

    /**
     * Splits a bill and returns the total amount owed per person.
     *
     * @param bill the complete bill containing people and dishes
     * @return a map of person name → total amount owed (BigDecimal)
     *
     * TODO: Implement this method.
     *   Steps to guide you:
     *   1. Create an empty Map<String, BigDecimal> to hold running totals.
     *      Initialise each person's total to BigDecimal.ZERO.
     *   2. Loop over each Dish in bill.getDishes().
     *   3. For each dish, determine how many people shared it (dish.getSharers().size()).
     *   4. Divide the dish price by the number of sharers to get each person's share.
     *      Use MoneyUtils.divide() for this — do NOT use dish.getPrice().divide() directly,
     *      because dividing BigDecimal without a RoundingMode can throw an exception.
     *   5. For each person in dish.getSharers(), add their share to the running total map.
     *      Use Map.merge() or get-then-put to accumulate totals.
     *   6. Return the completed map.
     */
    public Map<String, BigDecimal> splitBill(Bill bill) {
        // TODO: implement
        throw new UnsupportedOperationException("splitBill() is not yet implemented");
    }
}
