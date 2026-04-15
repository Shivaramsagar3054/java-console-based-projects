import java.util.*;

class Train {
    int trainNo;
    boolean[] seats; // true = booked, false = available

    Train(int trainNo, int totalSeats) {
        this.trainNo = trainNo;
        seats = new boolean[totalSeats];
    }

    void displaySeats() {
        System.out.println("\nTrain " + trainNo + " Seat Availability:");
        for (int i = 0; i < seats.length; i++) {
            if (seats[i]) {
                System.out.print("[X] "); // booked
            } else {
                System.out.print("[" + (i + 1) + "] "); // available
            }
        }
        System.out.println();
    }

    void bookSeat(int seatNo) {
        if (seatNo < 1 || seatNo > seats.length) {
            System.out.println("Invalid seat number!");
        } else if (seats[seatNo - 1]) {
            System.out.println("Seat already booked!");
        } else {
            seats[seatNo - 1] = true;
            System.out.println("Seat " + seatNo + " booked successfully!");
        }
    }

    void cancelSeat(int seatNo) {
        if (seatNo < 1 || seatNo > seats.length) {
            System.out.println("Invalid seat number!");
        } else if (!seats[seatNo - 1]) {
            System.out.println("Seat already empty!");
        } else {
            seats[seatNo - 1] = false;
            System.out.println("Seat " + seatNo + " cancelled successfully!");
        }
    }
}

public class RailwayReservationSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create trains
        Train train1 = new Train(101, 10);
        Train train2 = new Train(102, 10);

        Train[] trains = {train1, train2};

        while (true) {
            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. View Seats");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter Train Number (101 / 102): ");
            int trainNo = sc.nextInt();

            Train selectedTrain = null;
            for (Train t : trains) {
                if (t.trainNo == trainNo) {
                    selectedTrain = t;
                    break;
                }
            }

            if (selectedTrain == null) {
                System.out.println("Invalid Train Number!");
                continue;
            }

            switch (choice) {
                case 1:
                    selectedTrain.displaySeats();
                    break;

                case 2:
                    System.out.print("Enter seat number to book: ");
                    int seatBook = sc.nextInt();
                    selectedTrain.bookSeat(seatBook);
                    break;

                case 3:
                    System.out.print("Enter seat number to cancel: ");
                    int seatCancel = sc.nextInt();
                    selectedTrain.cancelSeat(seatCancel);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}