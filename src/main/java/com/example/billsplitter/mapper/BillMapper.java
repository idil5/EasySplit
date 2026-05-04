package com.example.billsplitter.mapper;

import com.example.billsplitter.dto.BillRequest;
import com.example.billsplitter.dto.BillResultDto;
import com.example.billsplitter.dto.PersonTotalDto;
import com.example.billsplitter.model.Bill;
import com.example.billsplitter.model.Dish;
import com.example.billsplitter.model.Person;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * RESPONSIBILITY (Person 3):
 * Converts between DTOs (what the outside world sends/receives)
 * and domain model objects (what the service works with).
 *
 * MAPPING DIRECTION:
 *   BillRequest  ──toModel()──▶  Bill          (incoming: JSON → model)
 *   Map<String, BigDecimal>  ──toDto()──▶  BillResultDto  (outgoing: model → JSON)
 *
 * WHY A SEPARATE MAPPER?
 * The controller should not build model objects, and the service should not
 * know about DTOs. The mapper keeps those layers cleanly separated.
 *
 * @Component tells Spring to manage this class as a bean so it can be
 * injected into BillController with @Autowired or constructor injection.
 */
@Component
public class BillMapper {

    /**
     * Converts an incoming BillRequest DTO into a Bill domain object.
     *
     * @param request the raw DTO received from the HTTP request body
     * @return a Bill model object ready for the service to process
     *
     * TODO: Implement this method.
     *   Steps:
     *   1. Convert each name in request.getPeople() into a Person object.
     *      You may need a helper Map<String, Person> so you can look up a Person by name
     *      when building the dish sharers list.
     *   2. Convert each DishDto in request.getDishes() into a Dish object.
     *      For each DishDto, look up the Person objects for each name in dto.getSharedBy().
     *   3. Create and return a new Bill with the people list and dishes list.
     */
    public Bill toModel(BillRequest request) {
        // TODO: implement
        throw new UnsupportedOperationException("toModel() is not yet implemented");
    }

    /**
     * Converts the service result (a map of name → amount) into a BillResultDto
     * that Spring will serialize to JSON and send back in the HTTP response.
     *
     * @param totals a map where each key is a person's name and the value is what they owe
     * @return a BillResultDto containing a list of PersonTotalDto objects
     *
     * TODO: Implement this method.
     *   Steps:
     *   1. Iterate over totals.entrySet().
     *   2. For each entry, create a PersonTotalDto(entry.getKey(), entry.getValue()).
     *   3. Collect them into a List<PersonTotalDto>.
     *   4. Wrap the list in a new BillResultDto and return it.
     */
    public BillResultDto toDto(Map<String, BigDecimal> totals) {
        // TODO: implement
        throw new UnsupportedOperationException("toDto() is not yet implemented");
    }
}
