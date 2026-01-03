import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {
    private List<Vehicle> vehicles;
    private Scanner scanner;

    public FleetApp() {
        this.vehicles = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    printAllVehicles();
                    break;
                case "2":
                    addNewCar();
                    break;
                case "3":
                    addNewBus();
                    break;
                case "4":
                    showTotalInsuranceFees();
                    break;
                case "5":
                    showVehiclesOlderThan();
                    break;
                case "6":
                    performServiceForAll();
                    break;
                case "7":
                    running= false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n=== Vehicle Fleet Management System ===");
        System.out.println("1. Display all vehicles");
        System.out.println("2. Add a new car");
        System.out.println("3. Add a new bus");
        System.out.println("4. Show total insurance fees");
        System.out.println("5. Show vehicles older than a year");
        System.out.println("6. Perform service for all serviceable vehicles");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
            return;
        }

        System.out.println("\n=== All Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }

    private void addNewCar() {
        System.out.print("Enter car ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter base price: ");
        double basePrice = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter number of doors: ");
        int doors = Integer.parseInt(scanner.nextLine().trim());

        vehicles.add(new Car(id, model, year, basePrice, doors));
        System.out.println("Car added successfully!");
    }

    private void addNewBus() {
        System.out.print("Enter bus ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter base price: ");
        double basePrice = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter passenger capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine().trim());

        vehicles.add(new Bus(id, model, year, basePrice, capacity));
        System.out.println("Bus added successfully!");
    }

    private void showTotalInsuranceFees() {
        double totalFees = vehicles.stream()
                .mapToDouble(Vehicle::calculateInsuranceFee)
                .sum();

        System.out.println("\n=== Total Insurance Fees ===");
        System.out.printf("Total: $%.2f%n", totalFees);
    }

    private void showVehiclesOlderThan() {
        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("\n=== Vehicles Older Than " + year + " ===");
        vehicles.stream()
                .filter(v -> v.getYear() < year)
                .forEach(System.out::println);
    }

    private void performServiceForAll() {
        System.out.println("\n=== Performing Service ===");
        vehicles.stream()
                .filter(v -> v instanceof Servicable)
                .map(v -> (Servicable) v)
                .forEach(Servicable::performService);
    }

    public static void main(String[] args) {
        FleetApp app = new FleetApp();
        app.run();
    }
}