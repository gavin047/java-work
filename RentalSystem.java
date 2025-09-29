import java.util.*;
import java.io.Console;

// Car Class
class Car {
    private String carId;
    private String model;
    private boolean available;

    public Car(String carId, String model) {
        this.carId = carId;
        this.model = model;
        this.available = true;
    }

    public String getCarId() { return carId; }
    public String getModel() { return model; }
    public boolean isAvailable() { return available; }
    public void rentCar() { available = false; }
    public void returnCar() { available = true; }

    @Override
    public String toString() {
        return carId + " - " + model + " [" + (available ? "Available" : "Rented") + "]";
    }
}

// Customer Class
class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return customerId + " - " + name;
    }
}

// Rental Agency Class
class RentalAgency {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addCar(Car car) { cars.add(car); }
    public void addCustomer(Customer customer) { customers.add(customer); }

    public void showCars() {
        System.out.println("\nAvailable Cars:");
        for (Car c : cars) System.out.println(c);
    }

    public void rentCar(String carId, String customerId) {
        for (Car c : cars) {
            if (c.getCarId().equals(carId) && c.isAvailable()) {
                c.rentCar();
                System.out.println("✅ Car " + carId + " rented to " + customerId);
                return;
            }
        }
        System.out.println("❌ Car not available!");
    }
}

// Main Class
public class RentalSystem {
    // Login system with password masking
    public static boolean login() {
        Console console = System.console();
        Scanner sc = new Scanner(System.in);

        String correctUser = "Admin";
        String correctPass = "1234";
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter username: ");
            String user = sc.nextLine();

            String pass;
            if (console != null) {
                // Masked input
                char[] passwordArray = console.readPassword("Enter password: "); // password hashing 
                pass = new String(passwordArray);
            } else {
                // Fallback for IDE/VS Code
                System.out.print("Enter password: ");
                pass = sc.nextLine();
            }

            if (user.equals(correctUser) && pass.equals(correctPass)) {
                System.out.println("✅ Login successful!");
                return true;
            } else {
                attempts--;
                System.out.println("❌ Incorrect passcodes! Attempts left: " + attempts);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        if (!login()) {
            System.out.println("Too many incorrect attempts... Exiting.");
            return;
        }

        RentalAgency agency = new RentalAgency();

        // Add sample data
        agency.addCar(new Car("C001", "BMW M5"));
        agency.addCar(new Car("C002", "Volkswagen Golf GTI"));
        agency.addCustomer(new Customer("U001", "John Snow"));

        agency.showCars();

        // Demo: rent one car
        agency.rentCar("C001", "U001");
        agency.showCars();
    }
}
