import service.ReservationSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ReservationSystem system = new ReservationSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== RAILWAY RESERVATION =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Check Availability");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Prepare Chart");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: system.bookTicket(); break;
                case 2: system.checkAvailability(); break;
                case 3: system.cancelTicket(); break;
                case 4: system.prepareChart(); break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();   // ✅ CLOSE HERE
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}