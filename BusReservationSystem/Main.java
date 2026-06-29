package BusReservationSystem;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ReservationSystem system = new ReservationSystem();

    public static void main(String[] args) {
        if (login()) {
            showMenu();
        } else {
            System.out.println("Too many failed attempts. Exiting...");
        }
    }

    private static boolean login() {
        String validUser = "admin";
        String validPass = "admin123";
        int attempts = 3;

        System.out.println("=== Bus Reservation System Login ===");
        
        while (attempts > 0) {
            System.out.print("Username: ");
            String user = scanner.nextLine();
            System.out.print("Password: ");
            String pass = scanner.nextLine();

            if (user.equals(validUser) && pass.equals(validPass)) {
                System.out.println("Login Successful!\n");
                return true;
            } else {
                attempts--;
                System.out.println("Invalid credentials. Attempts remaining: " + attempts);
            }
        }
        return false;
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. View Available Buses");
            System.out.println("2. Book a Ticket");
            System.out.println("3. Cancel a Ticket");
            System.out.println("4. View All Passengers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    system.displayBuses();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    cancelTicket();
                    break;
                case 4:
                    system.displayPassengers();
                    break;
                case 5:
                    System.out.println("Thank you for using Bus Reservation System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void bookTicket() {
        System.out.println("\n--- Book Ticket ---");
        system.displayBuses();
        
        try {
            System.out.print("Enter Bus ID: ");
            int busId = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Passenger Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine());
            
            if (age <= 0) {
                 System.out.println("Invalid age.");
                 return;
            }

            system.bookTicket(name, age, busId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format.");
        }
    }

    private static void cancelTicket() {
        System.out.println("\n--- Cancel Ticket ---");
        try {
            System.out.print("Enter Booking ID to cancel: ");
            int bookingId = Integer.parseInt(scanner.nextLine());
            system.cancelTicket(bookingId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format.");
        }
    }
}
