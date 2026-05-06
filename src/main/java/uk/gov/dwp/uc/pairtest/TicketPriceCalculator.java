package uk.gov.dwp.uc.pairtest;

import uk.gov.dwp.uc.pairtest.domain.TicketTypeRequest;

public class TicketPriceCalculator {

    private static final int adultPrice = 25;
    private static final int childPrice = 15;

    public static TicketDTO calculate (TicketTypeRequest... ticketTypeRequests) {

        int totalAmount = 0;
        int totalSeats = 0;
        int ticketCount;

        for (TicketTypeRequest req: ticketTypeRequests) {

            ticketCount = req.getNoOfTickets();

            switch (req.getTicketType()){
                case ADULT:
                    totalAmount +=  ticketCount * adultPrice;
                    totalSeats = totalSeats + ticketCount;
                    break;

                case CHILD:
                    totalAmount += ticketCount * childPrice;
                    totalSeats = totalSeats + ticketCount;
                    break;

                case INFANT:
                    break;
            }
        }

        return new TicketDTO(totalAmount, totalSeats);
    }
}
