import java.util.*;


class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}


class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class Main {
    private static HashMap<Integer, String> employeeMap = new HashMap<>();
    private static HashMap<String, Double> productMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        employeeMap.put(id, name);
        System.out.println("Employee added successfully!");
    }

    public static void getEmployeeName() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        try {
            if (!employeeMap.containsKey(id))
                throw new EmployeeNotFoundException("Employee ID not found!");

            System.out.println("Name for ID " + id + ": " + employeeMap.get(id));
        }

        catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void displayEmployees() {
        if (employeeMap.isEmpty())
            System.out.println("No employees available.");
        else
            System.out.println("Employee Map: " + employeeMap);

    }

    public static void addProduct() {
        System.out.print("Enter Product ID: ");
        String id = sc.next();
        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();
        productMap.put(id, price);
        System.out.println("Product added successfully!");
    }

    public static void applyDiscount() {
        System.out.print("Enter Product ID: ");
        String productId = sc.next();
        System.out.print("Enter Discount Percentage: ");
        double discountPercent = sc.nextDouble();

        try {
            if (!productMap.containsKey(productId))
                throw new ProductNotFoundException("Product ID not found!");

            if (discountPercent < 0 || discountPercent > 100)
                throw new IllegalArgumentException("Discount percentage must be between 0 and 100!");

            double oldPrice = productMap.get(productId);
            double newPrice = oldPrice - (oldPrice * discountPercent / 100);
            productMap.put(productId, newPrice);
            System.out.println("New price for " + productId + ": $" + newPrice);

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void displayProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products available.");
        } else {
            System.out.println("Product Map: " + productMap);
        }
    }



    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Get Employee by ID");
            System.out.println("3. Display Employees");
            System.out.println("4. Add Product");
            System.out.println("5. Apply Discount to Product");
            System.out.println("6. Display Products");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> getEmployeeName();
                case 3 -> displayEmployees();
                case 4 -> addProduct();
                case 5 -> applyDiscount();
                case 6 -> displayProducts();
                case 7 -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
