# Vehicle Rental System

A simple Java console-based Vehicle Rental System developed as part of a Web Developer Intern OOP Assignment.

The application demonstrates fundamental Object-Oriented Programming concepts by modeling different types of vehicles, including Cars and Bikes. It allows users to view available vehicles, select a vehicle, enter a rental duration, and calculate the total rental amount.

---

## Table of Contents

- [Problem Statement](#problem-statement)
- [Objectives](#objectives)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Class Design](#class-design)
- [OOP Concepts Used](#oop-concepts-used)
- [Vehicle Types](#vehicle-types)
- [Rental Calculation](#rental-calculation)
- [Application Flow](#application-flow)
- [Example Usage](#example-usage)
- [Sample Output](#sample-output)
- [Requirements](#requirements)
- [How to Run](#how-to-run)
- [Testing](#testing)
- [Git and GitHub](#git-and-github)
- [Limitations](#limitations)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Problem Statement

A vehicle rental company rents different types of vehicles such as Cars and Bikes.

Every vehicle contains common information such as:

- Vehicle number
- Brand
- Rental price per day

Different types of vehicles can have their own additional information.

For example:

- A Car can have a number of seats.
- A Bike can have an engine capacity.

The rental system should allow users to:

1. Create different types of vehicles.
2. Store the required information for each vehicle.
3. Display vehicle details.
4. Calculate the rental amount for a given rental period.
5. Handle different types of vehicles appropriately.
6. Demonstrate the solution with multiple vehicle types.

---

## Objectives

The main objectives of this project are:

- Apply Object-Oriented Programming principles.
- Create a reusable parent class for common vehicle information.
- Use inheritance for different vehicle types.
- Use abstraction to define common vehicle behavior.
- Use encapsulation to protect object data.
- Use polymorphism to handle different vehicle types.
- Provide a simple console-based rental experience.

---

## Features

The application provides the following features:

- Display available vehicles.
- Support multiple vehicle types.
- Support Cars.
- Support Bikes.
- Display common vehicle information.
- Display vehicle-specific information.
- Allow the customer to select a vehicle.
- Accept the number of rental days.
- Calculate the total rental amount.
- Display the selected vehicle details.
- Demonstrate runtime polymorphism.
- Simple console-based interaction.

---

## Technologies Used

- **Java**
- **Object-Oriented Programming**
- **Java Scanner**
- **Git**
- **GitHub**
- **IntelliJ IDEA** for development

---

## Project Structure

```text
VehicleRentalSystem/
│
├── src/
│   └── com/
│       └── vehicalRentingSystem/
│           ├── App.java
│           ├── Vehicle.java
│           ├── Car.java
│           └── Bike.java
│
├── .gitignore
├── VehicleRentalSystem.iml
└── README.md
