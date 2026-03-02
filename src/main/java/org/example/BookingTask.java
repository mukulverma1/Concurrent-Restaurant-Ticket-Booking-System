package org.example;

public class BookingTask implements Runnable {

    private TicketCounter counter;
    private String name;
    private int seats;

    public BookingTask(TicketCounter counter, String name, int seats) {
        this.counter = counter;
        this.name = name;
        this.seats = seats;
    }

    @Override
    public void run() {
        counter.bookTicket(name, seats);
    }
}
