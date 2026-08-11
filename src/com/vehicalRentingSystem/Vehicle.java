package com.vehicalRentingSystem;

public abstract class Vehicle {

    private String vehicleNumber;
    private String brand;
    private double rentalPrice;

    public Vehicle(String vehicleNumber, String brand, double rentalPrice) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPrice = rentalPrice;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price: " + rentalPrice);
    }

    public abstract double calculateRentalAmount(int days);


}