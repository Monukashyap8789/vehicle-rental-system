package com.vehicalRentingSystem;

public class Bike extends Vehicle{

    private int engineCapacity;

    public Bike(String vehicleNumber, String brand,
                double rentalPrice,int engineCapacity){
        super(vehicleNumber, brand, rentalPrice);
        this.engineCapacity=engineCapacity;

    }
    @Override
    public double calculateRentalAmount(int days) {
        return getRentalPrice() * days;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();

        System.out.println("Engine Capacity: " + engineCapacity + " cc");
    }
}
