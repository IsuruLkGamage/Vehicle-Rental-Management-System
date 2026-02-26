import java.util.*;
import java.util.Scanner;

public class RentalApp {

    static ArrayList<Vehicle> vehicleList = new ArrayList<>();
    static double totalRentalIncome = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //Preloaded vehicles//
        vehicleList.add(new Car("C01", "Toyota", "Corolla", 5000, 5));
        vehicleList.add(new Van("V01", "Nissan", "Caravan", 8000, 1000));
        vehicleList.add(new Bike("B01", "Yamaha", "FZ", 3000, 150));

        Scanner sc = new Scanner(System.in);

        int mainChoice = 0;
        do {
            System.out.println("\n--- VEHICLE RENTAL SYSTEM ---");
            System.out.println ("1. Admin");
            System.out.println("2. Buyer");
            System.out.println("3. Exit");
            System.out.print("Choose your role: ");

            try {
                mainChoice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (mainChoice) {
                case 1 -> {
                    if (adminLogin()) adminMenu();
                    else System.out.println("Access denied!");
                }
                case 2 -> buyerMenu();
                case 3 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (mainChoice != 3);
    }

    //Admin Login//
    static boolean adminLogin() {
        System.out.print("Enter Admin username: ");
        String username = sc.nextLine();
        System.out.print("Enter Admin password: ");
        String password = sc.nextLine();
        return username.equalsIgnoreCase("admin") && password.equals("admin");
    }

    //Admin Menu//
    static void adminMenu() {
        int choice = 0;
        do {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View all vehicles");
            System.out.println("2. Add vehicle");
            System.out.println("3. Remove vehicle");
            System.out.println("4. View rented vehicles");
            System.out.println("5. View Total Income");
            System.out.println("6. Exit to main menu");
            System.out.print("Choose option: ");

            try { choice = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { continue; }

            switch (choice) {
                case 1 -> viewAllVehicles();
                case 2 -> addVehicle();
                case 3 -> removeVehicle();
                case 4 -> viewRentedVehicles();
                case 5 -> System.out.println("Total Rental Income: $" + totalRentalIncome);
                case 6 -> System.out.println("Returning...");
            }
        } while (choice != 6);
    }

    //Buyer Menu//
    static void buyerMenu() {
        int choice = 0;
        do {
            System.out.println("\n--- BUYER MENU ---");
            System.out.println("1. Rent Vehicle");
            System.out.println("2. Return Vehicle");
            System.out.println("3. Search Vehicle by ID");
            System.out.println("4. Exit to main menu");
            System.out.print("Choose option: ");

            try { choice = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { continue; }

            switch (choice) {
                case 1 -> buyerView();
                case 2 -> returnVehicle();
                case 3 -> searchVehicle();
                case 4 -> System.out.println("Returning...");
            }
        } while (choice != 4);
    }

    //View All Vehicles//
    static void viewAllVehicles() {
        for (Vehicle v : vehicleList) v.displayDetails();
    }

    //Add Vehicle
    static void addVehicle() {
        System.out.println("\nSelect Vehicle Type: 1. Car  2. Van  3. Bike");
        int type = Integer.parseInt(sc.nextLine());

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Vehicle v : vehicleList) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                System.out.println("Error: Vehicle ID must be unique!");
                return;
            }
        }

        System.out.print("Enter Brand: "); String brand = sc.nextLine();
        System.out.print("Enter Model: "); String model = sc.nextLine();
        System.out.print("Enter Rate per Day: "); double rate = Double.parseDouble(sc.nextLine());

        if (type == 1) {
            System.out.print("Seats: "); int s = Integer.parseInt(sc.nextLine());
            vehicleList.add(new Car(id, brand, model, rate, s));
        } else if (type == 2) {
            System.out.print("Cargo (kg): "); double kg = Double.parseDouble(sc.nextLine());
            vehicleList.add(new Van(id, brand, model, rate, kg));
        } else if (type == 3) {
            System.out.print("CC: "); int cc = Integer.parseInt(sc.nextLine());
            vehicleList.add(new Bike(id, brand, model, rate, cc));
        }
        System.out.println("Vehicle added successfully!");
    }

    //Remove Vehicle//
    static void removeVehicle() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        vehicleList.removeIf(v -> v.getVehicleId().equalsIgnoreCase(id));
    }

    //View Rented Vehicles//
    static void viewRentedVehicles() {
        for (Vehicle v : vehicleList) {
            if (!v.isAvailable()) v.displayDetails();
        }
    }

    static void returnVehicle() {
        System.out.print("Enter Vehicle ID to return: ");
        String id = sc.nextLine();
        for (Vehicle v : vehicleList) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                v.returnVehicle();
                System.out.println("Vehicle returned successfully!");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    //Search Vehicle//
    static void searchVehicle() {
        System.out.print("Enter Vehicle ID: ");
        String id = sc.nextLine();
        for (Vehicle v : vehicleList) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                v.displayDetails();
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    //Buyer View//
    static void buyerView() {
        viewAllVehicles();
        // Display output
        System.out.print("Enter your name: ");
        String cname = sc.nextLine();

        System.out.print("Enter your ID number: ");
        String customerId = sc.nextLine();

        System.out.print("Enter your contact number: ");
        String Ccontact = sc.nextLine();


        System.out.print("Enter your contact number: ");
        System.out.println("\n--- Customer Details ---");
        System.out.println("Name: " + cname);
        System.out.println("ID: " + customerId);
        System.out.println("Contact: " + Ccontact);
        System.out.print("Enter Vehicle ID to rent: ");
        String vehicleId = sc.nextLine();   // changed name

        System.out.print("Enter number of days: ");
        int days = Integer.parseInt(sc.nextLine());

        if (days <= 0) {
            System.out.println("Error: Rental days must be greater than zero.");
            return;
        }

        for (Vehicle v : vehicleList) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                if (!v.isAvailable()) {
                    System.out.println("Error: Vehicle already rented!");
                    return;
                }
                double cost = v.calculateRentalCost(days);
                v.rentVehicle();
                totalRentalIncome += cost;
                System.out.printf("Rent Confirmed! Total Cost: %.2f%n", cost);
                return;
            }
        }
    }
}
