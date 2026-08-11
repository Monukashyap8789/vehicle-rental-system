package com.vehicalRentingSystem;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");

        // Available vehicles
        Vehicle car = new Car(
                "KA01AB1234",
                "Toyota",
                2500,
                5
        );

        Vehicle bike = new Bike(
                "KA02XY5678",
                "Royal Enfield",
                1000,
                350
        );

        // Display available vehicles
        System.out.println("\n===== AVAILABLE VEHICLES =====");

        System.out.println("\n1. Car");
        car.displayDetails();

        System.out.println("\n2. Bike");
        bike.displayDetails();

        // Ask customer to select vehicle
        System.out.print("\nSelect Vehicle (1 or 2): ");
        int choice = scanner.nextInt();

        Vehicle selectedVehicle;

        if (choice == 1) {
            selectedVehicle = car;
        } else if (choice == 2) {
            selectedVehicle = bike;
        } else {
            System.out.println("Invalid vehicle choice.");
            scanner.close();
            return;
        }

        // Ask rental duration
        System.out.print("Enter Number of Rental Days: ");
        int days = scanner.nextInt();

        // Display selected vehicle
        System.out.println("\n===== SELECTED VEHICLE =====");
        selectedVehicle.displayDetails();

        // Calculate rental amount
        double amount = selectedVehicle.calculateRentalAmount(days);

        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: ₹" + amount);

        scanner.close();
    }
}