package app;

import service.BookingSystem;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== College Room Booking System =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> system.viewRooms();

                case 2 -> {
                    system.viewRooms();
                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(sc.nextLine().trim());
                    System.out.print("Enter start time (HH:mm): ");
                    LocalTime start = LocalTime.parse(sc.nextLine().trim());
                    System.out.print("Enter end time (HH:mm): ");
                    LocalTime end = LocalTime.parse(sc.nextLine().trim());

                    system.bookRoom(roomId, name, date, start, end);
                }

                case 3 -> system.viewBookings();

                case 4 -> {
                    system.viewBookings();
                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter date of booking (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(sc.nextLine().trim());

                    system.cancelBooking(roomId, name, date);
                }

                case 5 -> System.out.println("Thank you for using the system!");

                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
