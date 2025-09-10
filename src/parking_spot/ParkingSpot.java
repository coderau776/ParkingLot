package parking_spot;

import vehicle.Vehicle;

public class ParkingSpot {
    private int id;
    private Vehicle vehicle;
    private double price;
    private ParkingSpotType parkingSpotType;

    public ParkingSpot(int id, double price, ParkingSpotType parkingSpotType) {
        this.id = id;
        this.price = price;
        this.parkingSpotType = parkingSpotType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void removeVehicle() {
        this.vehicle = null;
    }

    public boolean isEmpty() {
        return this.vehicle == null;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setParkingSpotType(ParkingSpotType parkingSpotType) {
        this.parkingSpotType = parkingSpotType;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "id=" + id +
                ", vehicle=" + vehicle +
                ", price=" + price +
                ", parkingSpotType=" + parkingSpotType +
                '}';
    }
}
