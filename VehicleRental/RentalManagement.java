import java.util.ArrayList;

// Manages the agency's vehicles and their rental status.
public class RentalManagement {
    private final ArrayList<Vehicle> vehicles = new ArrayList<>();

    // Adds a vehicle. Its position gives it a number for rentals and returns.
    public void addVehicle(String name, String brand, int year,
        boolean insuranceIncluded, double dailyRate) {
        Vehicle vehicle = new Vehicle(name, brand);
        vehicle.setYear(year);
        vehicle.setInsuranceIncluded(insuranceIncluded);
        vehicle.setDailyRate(dailyRate);
        vehicles.add(vehicle);
    }

    // Lists vehicles that can be rented and reports whether any were found.
    public boolean displayAvailableVehicles() {
        boolean found = false;
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle vehicle = vehicles.get(i);
            if (vehicle.getAvailable()) {
                printVehicle(i + 1, vehicle);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles are available.");
        }
        return found;
    }

    // Searches all vehicles for a matching model name or brand.
    public void searchVehicles(String query, boolean byBrand) {
        boolean found = false;
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle vehicle = vehicles.get(i);
            String value = byBrand ? vehicle.getBrand() : vehicle.getName();
            if (value.equalsIgnoreCase(query)) {
                printVehicle(i + 1, vehicle);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching vehicles.");
        }
    }

    // Rents the selected vehicle if it is available.
    public void rentVehicle(int number) {
        Vehicle vehicle = findByNumber(number);
        if (vehicle == null) {
            System.out.println("Vehicle number not found.");
        } else if (!vehicle.getAvailable()) {
            System.out.println("This vehicle is already rented.");
        } else {
            vehicle.setAvailable(false);
            System.out.println("Rented: " + vehicle.getName());
        }
    }

    // Returns a vehicle only if it is currently rented.
    public void returnVehicle(int number) {
        Vehicle vehicle = findByNumber(number);
        if (vehicle == null) {
            System.out.println("Vehicle number not found.");
        } else if (vehicle.getAvailable()) {
            System.out.println("This vehicle is already available.");
        } else {
            vehicle.setAvailable(true);
            System.out.println("Returned: " + vehicle.getName());
        }
    }

    // Converts the displayed number to its zero-based list position.
    private Vehicle findByNumber(int number) {
        if (number < 1 || number > vehicles.size()) {
            return null;
        }
        return vehicles.get(number - 1);
    }

    // Prints the number, vehicle details and current availability on one line.
    private void printVehicle(int number, Vehicle vehicle) {
        String insurance = vehicle.getInsuranceIncluded() ? "included" : "not included";
        String status = vehicle.getAvailable() ? "available" : "rented";
        System.out.printf("#%d | %s %s | %d | %.2f SAR/day | Insurance: %s | %s%n",
                number, vehicle.getBrand(), vehicle.getName(), vehicle.getYear(),
                vehicle.getDailyRate(), insurance, status);
    }
}
