package uk.gov.dwp.uc.pairtest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import thirdparty.paymentgateway.TicketPaymentService;
import thirdparty.seatbooking.SeatReservationService;
import uk.gov.dwp.uc.pairtest.domain.TicketTypeRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TicketServiceImplTest {

    private TicketService ticketService;
    private SeatReservationService reservationService;
    private TicketPaymentService paymentService;

    @BeforeEach
    void setUp() {

        paymentService = mock(TicketPaymentService.class);
        reservationService = mock(SeatReservationService.class);

        ticketService = new TicketServiceImpl(paymentService, reservationService);
    }

    @Test
    void shouldProcessValidPurchase() {

        ticketService.purchaseTickets(1L, new TicketTypeRequest(TicketTypeRequest.Type.ADULT, 2),
                new TicketTypeRequest(TicketTypeRequest.Type.CHILD, 1)
        );

        verify(paymentService).makePayment(1, 65);
        verify(reservationService).reserveSeat(1, 3);
    }

    @Test
    void shouldThrowWhenAdultPresent() {
        assertThrows(RuntimeException.class, () -> ticketService.purchaseTickets(1L, new TicketTypeRequest(TicketTypeRequest.Type.CHILD, 1)
         )
        );

        verifyNoInteractions(paymentService, reservationService);
    }
}