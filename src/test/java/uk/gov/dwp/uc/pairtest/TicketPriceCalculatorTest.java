package uk.gov.dwp.uc.pairtest;

import org.junit.jupiter.api.Test;
import uk.gov.dwp.uc.pairtest.domain.TicketTypeRequest;

import static org.junit.jupiter.api.Assertions.*;

class TicketPriceCalculatorTest {

    @Test
    void shouldCalculateAmountAndSeatsCorrectly() {

        TicketDTO result = TicketPriceCalculator.calculate(
                new TicketTypeRequest(TicketTypeRequest.Type.ADULT, 2),
                new TicketTypeRequest(TicketTypeRequest.Type.CHILD, 1),
                new TicketTypeRequest(TicketTypeRequest.Type.INFANT, 1)
        );

        assertEquals(65, result.getTotalAmount());
        assertEquals(3, result.getTotalSeats());
    }

    @Test
    void shouldIgnoreInfants() {

        TicketDTO result = TicketPriceCalculator.calculate(
                new TicketTypeRequest(TicketTypeRequest.Type.INFANT, 5)
        );

        assertEquals(0, result.getTotalAmount());
        assertEquals(0, result.getTotalSeats());
    }
}