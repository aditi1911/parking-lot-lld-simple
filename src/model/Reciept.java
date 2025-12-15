package model;

import java.time.LocalDateTime;

public class Reciept {
    private final String ticketId;
    private final LocalDateTime exitTime;
    private final double amount;

    public Reciept(String ticketId, double amount){
        this.ticketId = ticketId;
        this.amount=amount;
        this.exitTime = LocalDateTime.now();
    }

    public String getTicketId() {
        return ticketId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }
}
