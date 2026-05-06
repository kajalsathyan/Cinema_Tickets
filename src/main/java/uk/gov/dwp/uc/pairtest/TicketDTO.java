package uk.gov.dwp.uc.pairtest;

public class TicketDTO {

    private final int totalAmount;
    private final int totalSeats;

    public TicketDTO(int totalAmount, int totalSeats) {
        this.totalAmount = totalAmount;
        this.totalSeats = totalSeats;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getTotalSeats() {
        return totalSeats;
    }
}
