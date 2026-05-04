package com.example.billsplitter.controller;

import com.example.billsplitter.service.BillSplitService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * RESPONSIBILITY (Person 3):
 * Integration-style tests for BillController using Spring's MockMvc.
 *
 * HOW @WebMvcTest WORKS:
 * @WebMvcTest loads ONLY the web layer (controllers, mappers).
 * It does NOT start a real HTTP server or load the full Spring context.
 * This makes the tests fast.
 *
 * WHAT IS MockMvc?
 * MockMvc lets you simulate HTTP requests and inspect the responses
 * without running a real server.
 * Example:
 *   mockMvc.perform(post("/api/bills/split").contentType(...).content(...))
 *          .andExpect(status().isOk())
 *
 * WHAT IS @MockBean?
 * @MockBean replaces the real BillSplitService with a fake (mock) one.
 * This means the controller test does not depend on the service being implemented.
 * You use Mockito to define what the mock returns for specific inputs.
 *
 * NOTE: These tests will not compile until BillController compiles correctly.
 *       Get the skeleton to compile first, then fill in the tests.
 */
@WebMvcTest(BillController.class)
class BillControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // TODO: Add @MockBean for BillSplitService so Spring can inject a fake into the controller.
    //   Remove the placeholder below and add the proper @MockBean field.
    // @MockBean
    // private BillSplitService billSplitService;

    @Test
    void splitBill_validRequest_returns200() throws Exception {
        // TODO: Set up the mock service to return a fixed map when called.
        //   Example: when(billSplitService.splitBill(any())).thenReturn(Map.of("Alice", new BigDecimal("10.00")));
        //
        // TODO: Build a JSON string for the request body.
        // TODO: Use mockMvc.perform(post("/api/bills/split")...) to send the request.
        // TODO: Assert that the response status is 200 OK:
        //   .andExpect(status().isOk())
    }

    @Test
    void splitBill_emptyPeopleList_returnsBadRequest() {
        // TODO (Phase 2): Once you add validation, assert that sending an empty people list
        //   returns a 400 Bad Request.
        //   Leave this test empty for now.
    }
}
