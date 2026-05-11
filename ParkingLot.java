import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingSlot> slots;
    private static final double RATE_PER_HOUR = 20.0;

    public ParkingLot(int totalSlots) {
        slots = new ArrayList<>();

        for (int i = 1; i <= totalSlots; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public void parkVehicle(String vehicleNumber, String ownerName) {
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                Vehicle vehicle = new Vehicle(vehicleNumber, ownerName);
                slot.parkVehicle(vehicle);

                System.out.println("Vehicle parked successfully.");
                System.out.println("Assigned Slot: " + slot.getSlotNumber());
                return;
            }
        }
         System.out.println("Parking lot is full.");
    }

    public void removeVehicle(String vehicleNumber) {
        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() &&
                slot.getVehicle().getVehicleNumber().equals(vehicleNumber)) {

                Vehicle vehicle = slot.getVehicle();
                long exitTime = System.currentTimeMillis();

                double hours = (exitTime - vehicle.getEntryTime()) / (1000.0 * 60 * 60);

                if (hours < 1) {
                    hours = 1;
                }

                double fee = Math.ceil(hours) * RATE_PER_HOUR;

                System.out.println("Vehicle Exit Successful");
                System.out.println("Owner Name: " + vehicle.getOwnerName());
                System.out.println("Parking Fee: Rs." + fee);

                slot.removeVehicle();
                return;
                      
            }
        }

        System.out.println("Vehicle not found.");
    }

    public void displayParkingStatus() {
        System.out.println("\n===== Parking Status =====");

        for (ParkingSlot slot : slots) {
            if (slot.isOccupied()) {
                Vehicle vehicle = slot.getVehicle();

                System.out.println(
                    "Slot " + slot.getSlotNumber() +
                    " | Vehicle: " + vehicle.getVehicleNumber() +
                    " | Owner: " + vehicle.getOwnerName()
                );
            } else {
                System.out.println(
                    "Slot " + slot.getSlotNumber() + " is Empty"
                );
            }
        }
    }
}
