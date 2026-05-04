package com.example.billsplitter.controller;

import com.example.billsplitter.dto.BillRequest;
import com.example.billsplitter.dto.BillResultDto;
import com.example.billsplitter.mapper.BillMapper;
import com.example.billsplitter.model.Bill;
import com.example.billsplitter.service.BillSplitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

/**
 * RESPONSIBILITY (Person 3):
 * Handles all incoming HTTP requests related to bills.
 * This is the "front door" of your API.
 *
 * HOW SPRING CONTROLLERS WORK:
 * @RestController  = this class handles HTTP requests and returns data (not HTML views).
 *                   It combines @Controller + @ResponseBody.
 * @RequestMapping  = sets the base URL path for all endpoints in this class.
 * @PostMapping     = maps an HTTP POST request to a specific method.
 * @RequestBody     = tells Spring to read the HTTP request body and deserialize it into a Java object.
 *
 * DEPENDENCY INJECTION:
 * Spring automatically provides (injects) BillSplitService and BillMapper
 * through the constructor. You don't call "new BillSplitService()" yourself —
 * Spring manages those objects and hands them to you.
 */
@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillSplitService billSplitService;
    private final BillMapper billMapper;

    // Constructor injection — Spring calls this constructor and supplies the beans automatically.
    public BillController(BillSplitService billSplitService, BillMapper billMapper) {
        this.billSplitService = billSplitService;
        this.billMapper = billMapper;
    }

    /**
     * POST /api/bills/split
     *
     * Accepts a bill (people + dishes) and returns how much each person owes.
     *
     * @param request the deserialized JSON body from the client
     * @return 200 OK with a BillResultDto body
     *
     * TODO: Implement this method body.
     *   Steps:
     *   1. Use billMapper.toModel(request) to convert the DTO to a Bill domain object.
     *   2. Pass the Bill to billSplitService.splitBill(bill) to get the totals map.
     *   3. Use billMapper.toDto(totals) to convert the result to a BillResultDto.
     *   4. Return ResponseEntity.ok(resultDto) to send a 200 response with the body.
     *
     * WHAT IS ResponseEntity?
     * ResponseEntity lets you control the HTTP response: status code, headers, and body.
     * ResponseEntity.ok(body) is a shortcut for status 200 + the given body.
     */
    @PostMapping("/split")
    public ResponseEntity<BillResultDto> splitBill(@RequestBody BillRequest request) {
        // TODO: implement
        throw new UnsupportedOperationException("splitBill() endpoint is not yet implemented");
    }
}
