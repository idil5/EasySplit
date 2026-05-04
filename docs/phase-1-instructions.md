# Phase 1 — Manual Bill Split

## Goal
Implement the core bill-splitting logic so that `POST /api/bills/split` accepts a bill
and returns how much each person owes.

---

## What "done" looks like

Send this request:

```
POST http://localhost:8080/api/bills/split
Content-Type: application/json

{
  "people": ["Alice", "Bob", "Carol"],
  "dishes": [
    { "name": "Pizza",  "price": "18.00", "sharedBy": ["Alice", "Bob"] },
    { "name": "Salad",  "price": "9.00",  "sharedBy": ["Carol"] },
    { "name": "Drinks", "price": "9.00",  "sharedBy": ["Alice", "Bob", "Carol"] }
  ]
}
```

Receive this response:

```json
{
  "totals": [
    { "name": "Alice", "amountOwed": "12.00" },
    { "name": "Bob",   "amountOwed": "12.00" },
    { "name": "Carol", "amountOwed": "12.00" }
  ]
}
```

---

## Implementation checklist

Work through the files in this order. Each one builds on the previous.

### Person 1 — Model classes
- [ ] `Person.java` — add name field, constructor, getter
- [ ] `Dish.java`   — add name, price, sharers fields, constructor, getters
- [ ] `Bill.java`   — add people, dishes fields, constructor, getters

### Person 2 — Service and utilities
- [ ] `MoneyUtils.java`    — implement `divide()` and `round()`
- [ ] `BillSplitService.java` — implement `splitBill(Bill bill)`
- [ ] `BillSplitServiceTest.java` — fill in all four test methods

### Person 3 — API layer
- [ ] `DishDto.java`      — add fields, no-arg constructor, getters/setters
- [ ] `BillRequest.java`  — add fields, no-arg constructor, getters/setters
- [ ] `PersonTotalDto.java` — add fields, constructor, getters
- [ ] `BillResultDto.java` — add field, constructor, getter
- [ ] `BillMapper.java`   — implement `toModel()` and `toDto()`
- [ ] `BillController.java` — implement the `splitBill()` endpoint method
- [ ] `BillControllerTest.java` — fill in `splitBill_validRequest_returns200()`

---

## How the layers connect

```
HTTP Request (JSON)
       │
       ▼
  BillController         ← receives @RequestBody BillRequest
       │  calls billMapper.toModel(request)
       ▼
   BillMapper            ← converts BillRequest → Bill (domain model)
       │
       ▼
  BillSplitService       ← receives Bill, returns Map<String, BigDecimal>
       │  uses MoneyUtils for safe division
       ▼
   BillMapper            ← converts Map → BillResultDto
       │
       ▼
  HTTP Response (JSON)   ← 200 OK with BillResultDto body
```

---

## Tips and reminders

- **Always use `BigDecimal` for money.** Never `double` or `float`.
- Use `new BigDecimal("12.50")` (String constructor), not `new BigDecimal(12.50)`.
- When dividing, use `MoneyUtils.divide()` — not `.divide()` directly.
- Test with Postman, curl, or IntelliJ's built-in HTTP client.
- If the server throws `UnsupportedOperationException`, it means a TODO method hasn't been implemented yet.
- Stuck for 30 minutes? Ask the group.

---

## How to run the app

```bash
./mvnw spring-boot:run
```

Or run `BillSplitterApplication.java` directly from your IDE.

---

## How to run tests

```bash
./mvnw test
```
