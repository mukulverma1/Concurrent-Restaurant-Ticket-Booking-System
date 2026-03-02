package org.example;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicketCounter counter = new TicketCounter();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        while (true) {
            System.out.println("\n===== TICKET BOOKING SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Show Available Seats");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.println("Enter number of seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();

                    BookingTask task = new BookingTask(counter, name, seats);
                    executor.execute(task);
                    break;
                case 2:
                    counter.showAvailableSeats();
                    break;

                case 3:
                    executor.shutdown();
                    System.out.println("System closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        }
    }
}
