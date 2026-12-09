package com.example.demo.rentchatbot;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

@SpringBootApplication
public class chaatbot {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("          WELCOME TO ROOMFARE             ");
        System.out.println("       Room & Flat Rental Finder          ");

        System.out.print("Hello! What is your name? ");

        String userName = scanner.nextLine().trim();

        if (userName.isEmpty()) {
            userName = "Guest";
        }

        System.out.println("\nHello " + userName
                + "! Nice to meet you.");

        System.out.println("I am RoomFare Chatbot.");
        System.out.println("I can help you find rooms and flats.");

        boolean running = true;

        while (running) {

            showMenu();

            System.out.print("\nYou: ");

            String userInput = scanner.nextLine()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            if (userInput.equals("bye")
                    || userInput.equals("exit")
                    || userInput.equals("quit")) {

                running = false;
                continue;
            }

            if (userInput.contains("room")
                    || userInput.equals("1")) {

                findProperty("Single Room");

            } else if (userInput.contains("flat")
                    || userInput.contains("apartment")
                    || userInput.equals("2")) {

                findProperty("Flat / Apartment");

            } else if (userInput.contains("price")
                    || userInput.contains("budget")
                    || userInput.equals("3")) {

                System.out.println(
                        "Rental prices depend on location, "
                                + "property type and facilities."
                );

            } else if (userInput.contains("facilit")
                    || userInput.equals("4")) {

                showFacilities();

            } else if (userInput.contains("available")
                    || userInput.contains("vacant")
                    || userInput.equals("5")) {

                checkAvailability();

            } else if (userInput.contains("help")
                    || userInput.equals("6")) {

                showHelp();

            } else if (userInput.contains("hello")
                    || userInput.contains("hi")) {

                System.out.println(
                        "Hello " + userName
                                + "! How can I help you today?"
                );

            } else {

                System.out.println(getResponse(userInput));

            }
        }

        System.out.println("\nThank you, " + userName + "!");
        System.out.println("Thank you for using RoomFare.");
        System.out.println("Happy Room Hunting!");

        scanner.close();
    }

    // Display chatbot menu
    public static void showMenu() {

        System.out.println("\n--------------- ROOMFARE MENU ---------------");
        System.out.println("1. Find a Room");
        System.out.println("2. Find a Flat");
        System.out.println("3. Rental Price Information");
        System.out.println("4. Check Facilities");
        System.out.println("5. Check Availability Information");
        System.out.println("6. Help");
        System.out.println("Type 'bye' to exit.");
        System.out.println("----------------------------------------------");
    }

    // Find room or flat
    public static void findProperty(String propertyType) {

        System.out.println("          PROPERTY SEARCH");

        System.out.println("Property Type: " + propertyType);

        System.out.print("\nEnter your preferred location: ");

        String location = scanner.nextLine().trim();

        while (location.isEmpty()) {
            System.out.print("Location cannot be empty. Enter location: ");
            location = scanner.nextLine().trim();
        }

        System.out.print("Enter your maximum monthly budget (Rs.): ");

        double budget = readBudget();

        System.out.print("Enter preferred facilities "
                + "(Wi-Fi, Parking, Water, Kitchen, etc.): ");

        String facilities = scanner.nextLine().trim();

        if (facilities.isEmpty()) {
            facilities = "No specific preference";
        }

        System.out.println("\n========== YOUR SEARCH DETAILS ==========");

        System.out.println("Property Type : " + propertyType);
        System.out.println("Location      : " + location);
        System.out.println("Budget        : Rs. " + budget);
        System.out.println("Facilities    : " + facilities);

        System.out.println("------------------------------------------");

        System.out.println("Thank you! Your search details are collected.");

        System.out.println(
                "These preferences can be used to find matching properties."
        );

        System.out.println("==========================================");
    }

    // Validate rental budget
    public static double readBudget() {

        while (true) {

            String budgetInput = scanner.nextLine()
                    .replace(",", "")
                    .trim();

            try {

                double budget = Double.parseDouble(budgetInput);

                if (budget > 0) {
                    return budget;
                }

                System.out.print(
                        "Budget must be greater than zero. Enter again: "
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid amount! Enter a valid budget: "
                );
            }
        }
    }

    // Display available facilities
    public static void showFacilities() {

        System.out.println("\n========== PROPERTY FACILITIES ==========");

        System.out.println("1. Wi-Fi");
        System.out.println("2. Parking");
        System.out.println("3. Water Supply");
        System.out.println("4. Kitchen");
        System.out.println("5. Attached Bathroom");
        System.out.println("6. Furnished Room");
        System.out.println("7. Electricity");

        System.out.println("=========================================");
    }

    // Availability information
    public static void checkAvailability() {

        System.out.println("\n========== AVAILABILITY ==========");

        System.out.println(
                "Room and flat availability depends on current listings."
        );

        System.out.println(
                "Please search properties or contact the owner "
                        + "to confirm availability."
        );

        System.out.println("==================================");
    }

    // Help section
    public static void showHelp() {

        System.out.println("\n========== ROOMFARE HELP ==========");

        System.out.println("I can help you with:");

        System.out.println("- Finding single rooms");
        System.out.println("- Finding flats and apartments");
        System.out.println("- Searching by location");
        System.out.println("- Setting your rental budget");
        System.out.println("- Checking property facilities");
        System.out.println("- Understanding availability");

        System.out.println("\nExample questions:");

        System.out.println("Find a room");
        System.out.println("Find a flat");
        System.out.println("What is the rental price?");
        System.out.println("Show available facilities");

        System.out.println("===================================");
    }

    // Generate chatbot responses
    public static String getResponse(String userInput) {

        String[] responses = {

                "Sorry, I did not understand your question. "
                        + "Try asking about rooms or flats.",

                "I can help you find rental properties. "
                        + "Please type 'Find a room' or 'Find a flat'.",

                "Are you looking for a room or an apartment?",

                "Please tell me your preferred location and budget.",

                "Welcome to RoomFare! Let's find a suitable "
                        + "rental property for you."
        };
        Random random = new Random();

        int index = random.nextInt(responses.length);

        return responses[index];
    }
}
