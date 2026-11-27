import java.util.NoSuchElementException;
import java.util.Scanner;

// Provides the command-line menus for agents and clients.
public class Main {
    // Starts the system and lets the user select a role.
    public static void main(String[] args) {
        RentalManagement agency = new RentalManagement();

        // Sample vehicles are added only once, before the first menu.
        agency.addVehicle("Camry", "Toyota", 2023, true, 160.0);
        agency.addVehicle("Taurus", "Ford", 2022, false, 190.0);
        agency.addVehicle("Accord", "Honda", 2024, true, 180.0);

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Welcome to Vehicle Rental System ===");
                System.out.println("Select your role:");
                System.out.println("1. Agent\n2. Client\n3. Exit");
                int choice = readInt(input, "Enter your choice: ", 1, 3);
                if (choice == 1) {
                    agentMenu(input, agency);
                } else if (choice == 2) {
                    clientMenu(input, agency);
                } else {
                    System.out.println("Goodbye.");
                    return;
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed. Goodbye.");
        }
    }

    // Gives the agent access to all five fleet operations.
    private static void agentMenu(Scanner input, RentalManagement agency) {
        while (true) {
            System.out.println("\n--- Agent ---");
            System.out.println("1. Add a New Vehicle\n2. Display Available Vehicles");
            System.out.println("3. Search for a Vehicle\n4. Rent a Vehicle");
            System.out.println("5. Return a Vehicle\n6. Back to Main Menu");
            int choice = readInt(input, "Enter your choice: ", 1, 6);
            switch (choice) {
                case 1:
                    addFromInput(input, agency);
                    break;
                case 2:
                    agency.displayAvailableVehicles();
                    break;
                case 3:
                    System.out.println("1. Search by name\n2. Search by brand");
                    int field = readInt(input, "Enter your choice: ", 1, 2);
                    search(input, agency, field);
                    break;
                case 4:
                    if (agency.displayAvailableVehicles()) {
                        int number = readInt(input, "Vehicle number: ", 1, Integer.MAX_VALUE);
                        agency.rentVehicle(number);
                    }
                    break;
                case 5:
                    agency.returnVehicle(readInt(input, "Vehicle number: ", 1, Integer.MAX_VALUE));
                    break;
                case 6:
                    return;
            }
        }
    }

    // Allows a client to search by name or brand and go back to the main menu.
    private static void clientMenu(Scanner input, RentalManagement agency) {
        while (true) {
            System.out.println("\n--- Client ---");
            System.out.println("1. Search by name\n2. Search by brand\n3. Back to Main Menu");
            int choice = readInt(input, "Enter your choice: ", 1, 3);
            if (choice == 3) {
                return;
            }
            search(input, agency, choice);
        }
    }

    // Reads the details first so an incomplete entry is never added to the fleet.
    private static void addFromInput(Scanner input, RentalManagement agency) {
        String name = readText(input, "Model name: ");
        String brand = readText(input, "Brand: ");
        int year = readInt(input, "Manufacturing year: ", 1, Integer.MAX_VALUE);
        int insurance = readInt(input, "Insurance included? (1 = Yes, 2 = No): ", 1, 2);
        double rate = readRate(input);
        agency.addVehicle(name, brand, year, insurance == 1, rate);
        System.out.println("Added: " + brand + " " + name);
    }

    // Asks for the selected search field and shows matching vehicles.
    private static void search(Scanner input, RentalManagement agency, int field) {
        boolean byBrand = field == 2;
        String query = readText(input, byBrand ? "Brand: " : "Model name: ");
        agency.searchVehicles(query, byBrand);
    }

    // Prompts again when a required text field is blank.
    private static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Please enter a value.");
        }
    }

    // Reads a whole number within the allowed range.
    private static int readInt(Scanner input, String prompt, int min, int max) {
        while (true) {
            String text = readText(input, prompt);
            try {
                int value = Integer.parseInt(text);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // The same prompt is repeated for invalid numbers.
            }
            if (max == Integer.MAX_VALUE) {
                System.out.println("Please enter a positive whole number.");
            } else {
                System.out.println("Please enter a whole number from " + min + " to " + max + ".");
            }
        }
    }

    // Reads a nonnegative daily rental rate.
    private static double readRate(Scanner input) {
        while (true) {
            String text = readText(input, "Daily rate in SAR: ");
            try {
                double rate = Double.parseDouble(text);
                if (Double.isFinite(rate) && rate >= 0) {
                    return rate;
                }
            } catch (NumberFormatException e) {
                // The same prompt is repeated for invalid prices.
            }
            System.out.println("Enter a nonnegative price, for example 150.50.");
        }
    }
}
