package com.vehicalRentingSystem;

public class Car extends Vehicle {

    private int numberOfSeats;

    public Car(String vehicleNumber, String brand,
               double rentalPrice, int numberOfSeats) {

        super(vehicleNumber, brand, rentalPrice);
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public double calculateRentalAmount(int days) {
        return getRentalPrice() * days;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Number of Seats: " + numberOfSeats);
    }
}