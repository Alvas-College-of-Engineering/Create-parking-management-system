import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ParkingLot parkingLot = new ParkingLot(5);

        int choice;

        do {
            System.out.println("\n===== Parking Management System =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Parking Status");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();
switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNumber = sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String ownerName = sc.nextLine();

                    parkingLot.parkVehicle(vehicleNumber, ownerName);
                    break;

                case 2:
                    System.out.print("Enter Vehicle Number to Remove: ");
                    String removeVehicle = sc.nextLine();

                    parkingLot.removeVehicle(removeVehicle);
                    break;

                case 3:
                    parkingLot.displayParkingStatus();
                    break;

                case 4: System.out.println("Thank you for using Parking Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}