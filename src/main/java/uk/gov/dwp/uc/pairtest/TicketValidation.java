package uk.gov.dwp.uc.pairtest;

import uk.gov.dwp.uc.pairtest.domain.TicketTypeRequest;
import uk.gov.dwp.uc.pairtest.exception.InvalidPurchaseException;

public class TicketValidation {

    public static void validationCheck(Long accountId, TicketTypeRequest... ticketTypeRequests) {
        int totalNoOfTickets = 0;
        int adultCount = 0;
        int ticketCount;
        boolean hasChildOrInfant = false;

        if (accountId == null || accountId <= 0){
            throw new InvalidPurchaseException ("Invalid Account ID");
        }

        if (ticketTypeRequests == null || ticketTypeRequests.length == 0) {
            throw new InvalidPurchaseException("No tickets requested");
        }

        for (TicketTypeRequest req : ticketTypeRequests) {

            if (req == null) {
                throw new InvalidPurchaseException("Null ticket request");
            }

            ticketCount = req.getNoOfTickets();

            if (ticketCount <=0) {
                throw new InvalidPurchaseException("Invalid number of tickets requested");
            }

            totalNoOfTickets = totalNoOfTickets + ticketCount;

            if (req.getTicketType() == TicketTypeRequest.Type.ADULT) {
                adultCount = adultCount + ticketCount;
            }
        }

        if(totalNoOfTickets > 25) {
            throw new InvalidPurchaseException("Maximum ticket limit reached");
        }

        for (TicketTypeRequest req: ticketTypeRequests) {
            if (req.getTicketType() != TicketTypeRequest.Type.ADULT) {
                hasChildOrInfant = true;
                break;
            }
        }

        if (hasChildOrInfant && adultCount == 0) {
            throw new InvalidPurchaseException("At least one Adult required with child and infant");
        }
    }
}
