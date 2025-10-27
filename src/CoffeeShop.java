import java.util.Scanner;

public class CoffeeShop {
    private String coffeeType;
    private String size;
    private double pricePerCup;
    private int quantity;
    private boolean isHot;

    // Constants for pricing and configuration
    private static final double BASE_SMALL_PRICE = 3.00;
    private static final double BASE_MEDIUM_PRICE = 4.00;
    private static final double BASE_LARGE_PRICE = 5.00;
    private static final double MOCHA_SURCHARGE = 1.00;
    private static final double CAPPUCCINO_SURCHARGE = 0.50;
    private static final int HOT_COFFEE = 1;
    private static final int COLD_COFFEE = 2;

    public CoffeeShop(String coffeeType, String size, double pricePerCup, int quantity, boolean isHot) {
        this.coffeeType = coffeeType;
        this.size = size;
        this.pricePerCup = pricePerCup;
        this.quantity = quantity;
        this.isHot = isHot;
    }

    // 1. Renamed method for clarity
    public void makeOrder() {
        System.out.println("Making " + quantity + " " + size + " " + coffeeType);
        displayTemperatureInfo();
    }

    // 2. Extracted method for temperature display
    private void displayTemperatureInfo() {
        if (isHot) {
            System.out.println("Hot coffee order - Perfect for a cozy day!");
        } else {
            System.out.println("Iced coffee order - Refreshing and cool!");
        }
    }

    // 3. Method now returns value instead of just printing
    public double calculateTotalPrice() {
        return pricePerCup * quantity;
    }

    // 4. Extracted discount calculation logic
    public double calculateDiscountAmount(double discountPercentage) {
        return pricePerCup * (discountPercentage / 100);
    }

    // 5. Inline variable refactoring applied
    public void applyDiscount(double discountPercentage) {
        double newPrice = pricePerCup - calculateDiscountAmount(discountPercentage);
        System.out.println("Original price per cup: $" + String.format("%.2f", pricePerCup));
        System.out.println("Discount per cup: $" + String.format("%.2f", calculateDiscountAmount(discountPercentage)));
        System.out.println("New price per cup: $" + String.format("%.2f", newPrice));
        pricePerCup = newPrice;
    }

    // 6. Renamed method for better clarity
    public void displayOrderInfo() {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Coffee Type: " + coffeeType);
        System.out.println("Size: " + size);
        System.out.println("Price per cup: $" + String.format("%.2f", pricePerCup));
        System.out.println("Quantity: " + quantity);
        System.out.println("Temperature: " + (isHot ? "Hot" : "Cold"));
        System.out.println("=====================");
    }

    // 7. New method to display preparation steps based on temperature
    public void prepareCoffee() {
        System.out.println("\n--- Preparation Steps ---");
        System.out.println("1. Grinding " + coffeeType + " beans...");

        if (isHot) {
            prepareHotCoffee();
        } else {
            prepareColdCoffee();
        }

        System.out.println("4. Adding " + coffeeType + " specific ingredients...");
        System.out.println("5. Final touches...");
        System.out.println(" Your " + (isHot ? "hot" : "cold") + " " + coffeeType + " is ready!");
    }

    // 8. Extracted hot coffee preparation logic
    private void prepareHotCoffee() {
        System.out.println("2. Brewing with hot water...");
        System.out.println("3. Steaming and frothing milk...");
    }

    // 9. Extracted cold coffee preparation logic
    private void prepareColdCoffee() {
        System.out.println("2. Brewing with cold water (cold brew method)...");
        System.out.println("3. Adding ice and chilled ingredients...");
    }

    // 10. New method to calculate base price based on size and type
    public static double calculateBasePrice(String size, String coffeeType) {
        double price = 0.0;

        // Calculate base price based on size
        switch (size.toLowerCase()) {
            case "small":
                price = BASE_SMALL_PRICE;
                break;
            case "medium":
                price = BASE_MEDIUM_PRICE;
                break;
            case "large":
                price = BASE_LARGE_PRICE;
                break;
            default:
                price = BASE_MEDIUM_PRICE;
        }

        // Add surcharge for specific coffee types
        switch (coffeeType.toLowerCase()) {
            case "mocha":
                price += MOCHA_SURCHARGE;
                break;
            case "cappuccino":
                price += CAPPUCCINO_SURCHARGE;
                break;
        }

        return price;
    }

    // Getter methods
    public String getCoffeeType() { return coffeeType; }
    public String getSize() { return size; }
    public double getPricePerCup() { return pricePerCup; }
    public int getQuantity() { return quantity; }
    public boolean isHot() { return isHot; }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Welcome to the Interactive Coffee Shop! ");
        System.out.println("============================================");

        // Coffee type selection
        System.out.println("\nAvailable Coffee Types:");
        System.out.println("1. Latte - Smooth and creamy");
        System.out.println("2. Cappuccino - Rich and frothy (+$0.50)");
        System.out.println("3. Americano - Strong and bold");
        System.out.println("4. Mocha - Chocolatey delight (+$1.00)");
        System.out.print("Choose your coffee (1-4): ");
        int coffeeChoice;
        do {
            coffeeChoice = scanner.nextInt();
            if (coffeeChoice < 1 || coffeeChoice > 4)
                System.out.println("Invalid choice. Please enter 1–4.");
        } while (coffeeChoice < 1 || coffeeChoice > 4);
        scanner.nextLine(); // consume newline

        String coffeeType = "";
        switch (coffeeChoice) {
            case 1: coffeeType = "Latte"; break;
            case 2: coffeeType = "Cappuccino"; break;
            case 3: coffeeType = "Americano"; break;
            case 4: coffeeType = "Mocha"; break;
            default: coffeeType = "Latte";
        }

        // Size selection
        System.out.println("\nAvailable Sizes:");
        System.out.println("1. Small - $3.00");
        System.out.println("2. Medium - $4.00");
        System.out.println("3. Large - $5.00");
        System.out.print("Choose size (1-3): ");
        int sizeChoice;
        do {
            sizeChoice = scanner.nextInt();
            if (sizeChoice < 1 || sizeChoice > 3)
                System.out.println("Invalid choice. Please enter 1–3.");
        } while (sizeChoice < 1 || sizeChoice > 3);


        String size = "";
        switch (sizeChoice) {
            case 1: size = "Small"; break;
            case 2: size = "Medium"; break;
            case 3: size = "Large"; break;
            default: size = "Medium";
        }

        // Quantity input
        System.out.print("\nEnter quantity: ");
        int quantity = scanner.nextInt();

        // Temperature selection with enhanced user experience
        System.out.println("\nChoose Temperature:");
        System.out.println("1. Hot  - Warm and comforting");
        System.out.println("2. Cold  - Iced and refreshing");
        System.out.print("Choose temperature (1-2): ");
        int tempChoice = scanner.nextInt();

        boolean isHot = (tempChoice == HOT_COFFEE);

        // Calculate price
        double price = calculateBasePrice(size, coffeeType);

        // Create order
        CoffeeShop order = new CoffeeShop(coffeeType, size, price, quantity, isHot);

        // Display order summary
        order.displayOrderInfo();
        System.out.println("Total price: $" + String.format("%.2f", order.calculateTotalPrice()));

        // Discount application
        System.out.print("\nEnter discount percentage (0 for no discount): ");
        double discount = scanner.nextDouble();

        if (discount > 0) {
            order.applyDiscount(discount);
            System.out.println("New total price: $" + String.format("%.2f", order.calculateTotalPrice()));
        }

        // Prepare the order
        System.out.println("\n" + "=".repeat(40));
        order.makeOrder();
        order.prepareCoffee();

        System.out.println("\nThank you for your order! Enjoy your " +
                (isHot ? "hot" : "cold") + " " + coffeeType + "! ");

        System.out.println("\n Make sure to come back again!");

        scanner.close();
    }
}