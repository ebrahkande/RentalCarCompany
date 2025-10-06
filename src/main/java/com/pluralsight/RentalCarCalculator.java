package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    // --- Constants for Pricing ---
    private static final double BASIC_DAILY_RATE = 29.99;
    private static final double TOLL_TAG_DAILY_RATE = 3.95;
    private static final double GPS_DAILY_RATE = 2.95;
    private static final double ROADSIDE_DAILY_RATE = 3.95;
    private static final double UNDERAGE_SURCHARGE_PERCENT = 0.30; // 30%

    // The minimum age for a driver without a surcharge
    private static final int MIN_AGE_FOR_NO_SURCHARGE = 25;

    public static void main(String[] args) {
        // Step 1: Initialize Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Display welcome message
        System.out.println("🚗 Welcome to the Rental Car Cost Estimator! 🚗");
        System.out.println("------------------------------------------------");

        // Step 2: Prompt for basic rental information
        // We read the pickup date as a String as requested.
        System.out.print("Enter pickup date (e.g., YYYY-MM-DD): ");
        String pickupDate = scanner.nextLine();

        // We use a loop for the number of days to ensure valid integer input.
        int rentalDays = 0;
        while (rentalDays <= 0) {
            System.out.print("Enter number of days for the rental: ");
            if (scanner.hasNextInt()) {
                rentalDays = scanner.nextInt();
                if (rentalDays <= 0) {
                    System.out.println("Error: Rental days must be a positive number.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }
        scanner.nextLine(); // Consume the remaining newline

        // Step 3: Prompt for optional features
        // We prompt for options and store the decision (yes/no) and calculate
        // the daily cost for each option based on the daily rates.

        // Electronic Toll Tag
        System.out.print("Do you want an electronic toll tag ($" + TOLL_TAG_DAILY_RATE + "/day)? (yes/no): ");
        boolean hasTollTag = scanner.nextLine().trim().equalsIgnoreCase("yes");
        double tollTagCost = hasTollTag ? TOLL_TAG_DAILY_RATE * rentalDays : 0.0;

        // GPS
        System.out.print("Do you want a GPS ($" + GPS_DAILY_RATE + "/day)? (yes/no): ");
        boolean hasGps = scanner.nextLine().trim().equalsIgnoreCase("yes");
        double gpsCost = hasGps ? GPS_DAILY_RATE * rentalDays : 0.0;

        // Roadside Assistance
        System.out.print("Do you want roadside assistance ($" + ROADSIDE_DAILY_RATE + "/day)? (yes/no): ");
        boolean hasRoadside = scanner.nextLine().trim().equalsIgnoreCase("yes");
        double roadsideCost = hasRoadside ? ROADSIDE_DAILY_RATE * rentalDays : 0.0;

        // Step 4: Prompt for age to determine surcharge
        int age = 0;
        while (age <= 17) { // Assuming a minimum legal driving/rental age of 18
            System.out.print("Enter your current age: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                if (age <= 17) {
                    System.out.println("Error: Age must be 18 or older to rent a car.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a number for age.");
                scanner.next(); // Clear the invalid input
            }
        }

        scanner.close(); // Close the scanner as we're done with input.

        // Step 5: Calculate the components of the total cost

        // Basic Car Rental Cost
        double basicCarRental = BASIC_DAILY_RATE * rentalDays;

        // Options Cost (Sum of all selected daily options)
        double optionsCost = tollTagCost + gpsCost + roadsideCost;

        // Underage Driver Surcharge Calculation
        double underageSurcharge = 0.0;
        if (age < MIN_AGE_FOR_NO_SURCHARGE) {
            // Apply a 30% surcharge on the basic car rental cost.
            underageSurcharge = basicCarRental * UNDERAGE_SURCHARGE_PERCENT;
        }

        // Total Cost
        double totalCost = basicCarRental + optionsCost + underageSurcharge;

        // Step 6: Display the calculation breakdown and final cost

        System.out.println("\n------------------------------------------------");
        System.out.println("📅 Rental Summary");
        System.out.printf("Pickup Date: %s (%d days)\n", pickupDate, rentalDays);
        System.out.println("------------------------------------------------");

        System.out.printf("  Basic Car Rental ($%.2f/day): $%,10.2f\n", BASIC_DAILY_RATE, basicCarRental);
        System.out.println("------------------------------------------------");

        System.out.println("  Options Cost Breakdown:");
        System.out.printf("    Electronic Toll Tag: %s ($%,10.2f)\n", (hasTollTag ? "YES" : "NO"), tollTagCost);
        System.out.printf("    GPS:                 %s ($%,10.2f)\n", (hasGps ? "YES" : "NO"), gpsCost);
        System.out.printf("    Roadside Assistance: %s ($%,10.2f)\n", (hasRoadside ? "YES" : "NO"), roadsideCost);
        System.out.printf("  Total Options Cost:                $%,10.2f\n", optionsCost);
        System.out.println("------------------------------------------------");

        System.out.printf("  Underage Driver Surcharge (%s<25): $%,10.2f\n",
                (age < MIN_AGE_FOR_NO_SURCHARGE ? "YES" : "NO"), underageSurcharge);

        System.out.println("------------------------------------------------");
        System.out.printf("💰 TOTAL ESTIMATED COST:             $%,10.2f\n", totalCost);
        System.out.println("------------------------------------------------");
        System.out.println("Note: All taxes are incorporated into the fees shown.");
    }
}
