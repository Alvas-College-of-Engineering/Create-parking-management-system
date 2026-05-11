public class Vehicle {
    private String vehicleNumber;
    private String ownerName;
    private long entryTime;

    public Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.entryTime = System.currentTimeMillis();
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getEntryTime() {
        return entryTime;
    }
}