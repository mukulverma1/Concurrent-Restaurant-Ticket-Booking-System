package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantLock;

public class TicketCounter {

    private int availableSeats = 100;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String name, int seats) {
        lock.lock(); // only one thread at a time
        try {
            if (availableSeats >= seats) {
                Thread.sleep(100); // simulate processing
                availableSeats -= seats;
                String time = LocalDateTime.now().toString();
                String record = name + " | Seats: " + seats +
                        " | Time: " + time +
                        " | Remaining Seats: " + availableSeats;
                System.out.println("✅ BOOKED -> " + record);
                saveToFile(record);
            } else {
                System.out.println("❌ Not enough seats for " + name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void showAvailableSeats() {
        System.out.println("🎟️ Available Seats: " + availableSeats);
    }

    private void saveToFile(String data) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
