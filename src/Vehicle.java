import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private String vehicleId;
    private String brand;
    private String model;
    private double baseRatePerDay;
    private boolean isAvailable;
    private int rentalDays;

    public Vehicle(String vehicleId, String brand, String model, double baseRatePerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.baseRatePerDay = baseRatePerDay;
        this.isAvailable = true;
        this.rentalDays = 0;
    }

    // Getters and setters//
    public String getVehicleId() {
        return vehicleId; }
    public String getBrand() {
        return brand; }
    public String getModel() {
        return model; }
    public double getBaseRatePerDay() {
        return baseRatePerDay; }
    public boolean isAvailable() {
        return isAvailable; }
    public int getRentalDays() {
        return rentalDays; }

    public void setAvailable(boolean available) {
        isAvailable = available; }
    public void setRentalDays(int days) {
        rentalDays = days; }

    public void displayDetails() {
        System.out.printf("ID: %s | %s %s | Rate: %.2f | Available: %b%n",
                vehicleId, brand, model, baseRatePerDay, isAvailable);
    }

    public void rentVehicle() {
        this.isAvailable = false;
    }

    public void returnVehicle() {
        this.isAvailable = true;
        this.rentalDays = 0;
    }

    // Abstract method for polymorphism//
    public abstract double calculateRentalCost(int days);
}
