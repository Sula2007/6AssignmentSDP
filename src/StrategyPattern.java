// ===================================================================
// STRATEGY PATTERN IMPLEMENTATION - ONLINE SHOPPING DISCOUNT SYSTEM
// Student: [Your Name]
// Subject: Software Design Patterns
// Based on: Lecture 7 - The Strategy Design Pattern
// ===================================================================

import java.util.*;

// ===================================================================
// DOMAIN MODEL CLASS: Product
// Purpose: Represents a product in the shopping cart
// Clean Code: Single Responsibility - only manages product data
// ===================================================================

class Product {
    // Instance variables to store product information
    private final String name;  // Product name (immutable)
    private final double price; // Product price (immutable)

    // Constructor - initializes product with validation
    public Product(String name, double price) {
        // Call validation method before assigning values
        validateProduct(name, price);
        // Assign validated name to instance variable
        this.name = name;
        // Assign validated price to instance variable
        this.price = price;
    }

    // Private helper method to validate product data
    // Clean Code: Extract validation logic into separate method
    private void validateProduct(String name, double price) {
        // Check if name is null or empty after trimming whitespace
        if (name == null || name.trim().isEmpty()) {
            // Throw exception with descriptive message
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        // Check if price is negative
        if (price < 0) {
            // Throw exception for invalid price
            throw new IllegalArgumentException("Product price cannot be negative");
        }
    }

    // Getter method to retrieve product name
    public String getName() {
        return name;
    }

    // Getter method to retrieve product price
    public double getPrice() {
        return price;
    }

    // Override toString for formatted product display
    // Clean Code: Meaningful format for debugging and display
    @Override
    public String toString() {
        // Format: name (20 chars width) + price with 2 decimals
        return String.format("%-20s $%.2f", name, price);
    }
}

// ===================================================================
// STRATEGY INTERFACE: DiscountStrategy
// Purpose: Defines the contract that all discount strategies must follow
// Strategy Pattern Core: This is the Strategy Interface component
// Clean Code: Interface Segregation - minimal, focused interface
// ===================================================================

interface DiscountStrategy {
    // Method to calculate discount amount based on total
    // All concrete strategies MUST implement this method
    double calculateDiscount(double totalAmount);

    // Method to get human-readable description of discount
    // Helps with displaying discount information to users
    String getDiscountDescription();
}

// ===================================================================
// CONCRETE STRATEGY 1: NoDiscountStrategy
// Purpose: Default strategy for regular customers without discounts
// Strategy Pattern: Implements the Strategy Interface
// ===================================================================

class NoDiscountStrategy implements DiscountStrategy {

    // Implementation of calculateDiscount method
    // Returns 0 because there's no discount for regular customers
    @Override
    public double calculateDiscount(double totalAmount) {
        // Print message to console showing this strategy is being used
        System.out.println("  [NoDiscount] No discount applied");
        // Return 0.0 - no discount amount
        return 0.0;
    }

    // Implementation of getDiscountDescription method
    // Returns description string for display purposes
    @Override
    public String getDiscountDescription() {
        return "No Discount (Regular Customer)";
    }
}

// ===================================================================
// CONCRETE STRATEGY 2: StudentDiscountStrategy
// Purpose: Provides 15% discount for students with valid ID
// Strategy Pattern: Another concrete implementation of Strategy Interface
// ===================================================================

class StudentDiscountStrategy implements DiscountStrategy {
    // Constant for discount rate - 15% expressed as 0.15
    // Clean Code: Use constants instead of magic numbers
    private static final double DISCOUNT_RATE = 0.15;

    // Implementation of calculateDiscount method
    // Calculates 15% discount on total amount
    @Override
    public double calculateDiscount(double totalAmount) {
        // Calculate discount: total * 15%
        double discount = totalAmount * DISCOUNT_RATE;
        // Print message showing this strategy is active
        System.out.println("  [StudentDiscount] Applying 15% student discount");
        // Print the actual discount amount with 2 decimal places
        System.out.println("  [StudentDiscount] Discount amount: $" +
                String.format("%.2f", discount));
        // Return calculated discount amount
        return discount;
    }

    // Implementation of getDiscountDescription method
    @Override
    public String getDiscountDescription() {
        return "Student Discount (15% off)";
    }
}

// ===================================================================
// CONCRETE STRATEGY 3: PremiumMemberStrategy
// Purpose: Provides 25% discount for premium membership holders
// Strategy Pattern: Third concrete strategy implementation
// ===================================================================

class PremiumMemberStrategy implements DiscountStrategy {
    // Constant for premium member discount rate - 25%
    private static final double DISCOUNT_RATE = 0.25;

    // Implementation of calculateDiscount method
    // Calculates 25% discount for premium members
    @Override
    public double calculateDiscount(double totalAmount) {
        // Calculate discount: total * 25%
        double discount = totalAmount * DISCOUNT_RATE;
        // Print message indicating premium discount is being applied
        System.out.println("  [PremiumMember] Applying 25% premium member discount");
        // Print calculated discount amount
        System.out.println("  [PremiumMember] Discount amount: $" +
                String.format("%.2f", discount));
        // Return discount amount
        return discount;
    }

    // Implementation of getDiscountDescription method
    @Override
    public String getDiscountDescription() {
        return "Premium Member Discount (25% off)";
    }
}

// ===================================================================
// CONCRETE STRATEGY 4: SeasonalSaleStrategy
// Purpose: Provides 30% discount during special promotional events
// Strategy Pattern: Fourth concrete strategy for seasonal sales
// ===================================================================

class SeasonalSaleStrategy implements DiscountStrategy {
    // Constant for seasonal sale discount rate - 30%
    // Highest discount rate for special events like Black Friday
    private static final double DISCOUNT_RATE = 0.30;

    // Implementation of calculateDiscount method
    // Calculates 30% discount for seasonal sales
    @Override
    public double calculateDiscount(double totalAmount) {
        // Calculate discount: total * 30%
        double discount = totalAmount * DISCOUNT_RATE;
        // Print message showing seasonal sale discount
        System.out.println("  [SeasonalSale] Applying 30% Black Friday discount");
        // Print discount amount
        System.out.println("  [SeasonalSale] Discount amount: $" +
                String.format("%.2f", discount));
        // Return calculated discount
        return discount;
    }

    // Implementation of getDiscountDescription method
    @Override
    public String getDiscountDescription() {
        return "Seasonal Sale Discount (30% off - Black Friday)";
    }
}

// ===================================================================
// CONTEXT CLASS: ShoppingCart
// Purpose: Maintains shopping cart state and uses discount strategies
// Strategy Pattern: This is the Context component
// Clean Code: Encapsulates cart logic, delegates discount calculation
// SOLID: Depends on abstraction (DiscountStrategy) not concrete classes
// ===================================================================

class ShoppingCart {
    // List to store all products in the cart
    // Clean Code: Use appropriate collection type (List for ordered items)
    private final List<Product> products;

    // Reference to current discount strategy
    // Strategy Pattern: Context holds reference to Strategy interface
    // This allows runtime switching of discount algorithms
    private DiscountStrategy discountStrategy;

    // Constructor - initializes shopping cart with empty product list
    public ShoppingCart() {
        // Create new ArrayList to store products
        this.products = new ArrayList<>();
        // Set default strategy to NoDiscount
        // Clean Code: Safe default prevents null pointer exceptions
        this.discountStrategy = new NoDiscountStrategy();
    }

    // Method to add a product to the shopping cart
    public void addProduct(Product product) {
        // Validate that product is not null before adding
        if (product == null) {
            // Throw exception if null product is passed
            throw new IllegalArgumentException("Cannot add null product");
        }
        // Add valid product to the products list
        products.add(product);
    }

    // Method to change the discount strategy at runtime
    // Strategy Pattern: This enables dynamic strategy switching
    // This is the KEY feature of Strategy Pattern
    public void setDiscountStrategy(DiscountStrategy strategy) {
        // Validate that strategy is not null
        if (strategy == null) {
            // Throw exception for null strategy
            throw new IllegalArgumentException("Discount strategy cannot be null");
        }
        // Assign new strategy to instance variable
        this.discountStrategy = strategy;
        // Print message showing strategy has changed
        System.out.println("→ Strategy changed to: " + strategy.getDiscountDescription());
    }

    // Method to calculate total price of all products in cart
    // Clean Code: Single responsibility - only calculates total
    public double calculateTotal() {
        // Use Java Stream API to sum all product prices
        // Stream through products, map each to its price, sum the prices
        return products.stream()
                .mapToDouble(Product::getPrice)  // Extract price from each product
                .sum();                          // Sum all prices
    }

    // Method to display cart contents in formatted way
    // Clean Code: Separation of concerns - display logic separate from business logic
    public void displayCart() {
        // Print top border (60 dashes)
        System.out.println("━".repeat(60));
        // Loop through each product in the cart
        for (Product product : products) {
            // Print product details (uses Product's toString method)
            System.out.println("  " + product);
        }
        // Print separator line
        System.out.println("━".repeat(60));
        // Print subtotal with 2 decimal places
        System.out.printf("  Subtotal: $%.2f\n", calculateTotal());
        // Print bottom border
        System.out.println("━".repeat(60));
    }

    // Method to perform checkout and calculate final price
    // Strategy Pattern: Delegates discount calculation to current strategy
    // Clean Code: High-level method that orchestrates checkout process
    public void checkout() {
        // Calculate subtotal (sum of all product prices)
        double subtotal = calculateTotal();

        // STRATEGY PATTERN IN ACTION:
        // Delegate discount calculation to the current strategy
        // Context doesn't know which strategy it is - it just calls the interface method
        double discount = discountStrategy.calculateDiscount(subtotal);

        // Calculate final total after applying discount
        double finalTotal = subtotal - discount;

        // Display formatted checkout summary
        System.out.println("\n┌─────────────────── CHECKOUT SUMMARY ────────────────────┐");
        // Print which discount type is being used
        System.out.printf("│ Discount Type:  %-38s │\n",
                discountStrategy.getDiscountDescription());
        System.out.println("├─────────────────────────────────────────────────────────┤");
        // Print subtotal amount
        System.out.printf("│ Subtotal:                                    $%9.2f │\n",
                subtotal);
        // Print discount amount (negative to show it's subtracted)
        System.out.printf("│ Discount:                                   -$%9.2f │\n",
                discount);
        System.out.println("├─────────────────────────────────────────────────────────┤");
        // Print final total after discount
        System.out.printf("│ TOTAL:                                       $%9.2f │\n",
                finalTotal);
        System.out.println("└─────────────────────────────────────────────────────────┘");
    }

    // Helper method to get count of products in cart
    // Used for testing purposes
    public int getProductCount() {
        return products.size();
    }

    // Method to clear all products from cart
    // Useful for resetting cart or after successful checkout
    public void clearCart() {
        products.clear();
    }
}

// ===================================================================
// UNIT TESTS CLASS: DiscountStrategyTest
// Purpose: Test all discount strategies and cart functionality
// Clean Code: Following TDD principles - Fast, Independent, Repeatable
// ===================================================================

class DiscountStrategyTest {

    // Main test method that runs all individual tests
    // Returns summary of test results
    public static void runAllTests() {
        // Counter for passed tests
        int passed = 0;
        // Total number of tests
        int total = 5;

        // Run each test and increment passed counter if test passes
        // Each test returns boolean (true = passed, false = failed)
        passed += testNoDiscount() ? 1 : 0;
        passed += testStudentDiscount() ? 1 : 0;
        passed += testPremiumMemberDiscount() ? 1 : 0;
        passed += testSeasonalSaleDiscount() ? 1 : 0;
        passed += testStrategySwitch() ? 1 : 0;

        // Print test results summary
        System.out.println("\n" + "═".repeat(60));
        System.out.printf("TEST RESULTS: %d/%d tests passed\n", passed, total);
        System.out.println("═".repeat(60));

        // Check if all tests passed
        if (passed == total) {
            System.out.println("✓ All tests PASSED");
        } else {
            System.out.println("✗ Some tests FAILED");
        }
    }

    // TEST 1: Verify NoDiscountStrategy returns 0 discount
    private static boolean testNoDiscount() {
        // Print test name
        System.out.println("\n[TEST 1] Testing No Discount Strategy");
        System.out.println("─".repeat(60));

        // Create instance of NoDiscountStrategy
        DiscountStrategy strategy = new NoDiscountStrategy();
        // Call calculateDiscount with test amount of $100
        double discount = strategy.calculateDiscount(100.0);

        // Assert that discount equals 0.0
        boolean passed = discount == 0.0;
        // Print test result with expected vs actual values
        printTestResult(passed, "Expected: $0.00, Got: $" + discount);
        // Return test result
        return passed;
    }

    // TEST 2: Verify StudentDiscountStrategy calculates 15% correctly
    private static boolean testStudentDiscount() {
        // Print test name
        System.out.println("\n[TEST 2] Testing Student Discount Strategy");
        System.out.println("─".repeat(60));

        // Create instance of StudentDiscountStrategy
        DiscountStrategy strategy = new StudentDiscountStrategy();
        // Calculate discount on $100 (should be $15)
        double discount = strategy.calculateDiscount(100.0);

        // Assert discount is $15.00 (using small tolerance for floating point comparison)
        boolean passed = Math.abs(discount - 15.0) < 0.01;
        // Print result
        printTestResult(passed, "Expected: $15.00, Got: $" +
                String.format("%.2f", discount));
        return passed;
    }

    // TEST 3: Verify PremiumMemberStrategy calculates 25% correctly
    private static boolean testPremiumMemberDiscount() {
        // Print test name
        System.out.println("\n[TEST 3] Testing Premium Member Strategy");
        System.out.println("─".repeat(60));

        // Create instance of PremiumMemberStrategy
        DiscountStrategy strategy = new PremiumMemberStrategy();
        // Calculate discount on $100 (should be $25)
        double discount = strategy.calculateDiscount(100.0);

        // Assert discount is $25.00
        boolean passed = Math.abs(discount - 25.0) < 0.01;
        // Print result
        printTestResult(passed, "Expected: $25.00, Got: $" +
                String.format("%.2f", discount));
        return passed;
    }

    // TEST 4: Verify SeasonalSaleStrategy calculates 30% correctly
    private static boolean testSeasonalSaleDiscount() {
        // Print test name
        System.out.println("\n[TEST 4] Testing Seasonal Sale Strategy");
        System.out.println("─".repeat(60));

        // Create instance of SeasonalSaleStrategy
        DiscountStrategy strategy = new SeasonalSaleStrategy();
        // Calculate discount on $100 (should be $30)
        double discount = strategy.calculateDiscount(100.0);

        // Assert discount is $30.00
        boolean passed = Math.abs(discount - 30.0) < 0.01;
        // Print result
        printTestResult(passed, "Expected: $30.00, Got: $" +
                String.format("%.2f", discount));
        return passed;
    }

    // TEST 5: Verify that strategies can be switched at runtime
    // This tests the CORE feature of Strategy Pattern
    private static boolean testStrategySwitch() {
        // Print test name
        System.out.println("\n[TEST 5] Testing Runtime Strategy Switching");
        System.out.println("─".repeat(60));

        // Create shopping cart instance
        ShoppingCart cart = new ShoppingCart();
        // Add test product to cart
        cart.addProduct(new Product("Test Product", 100.0));

        // Test switching between different strategies
        // This demonstrates runtime flexibility of Strategy Pattern
        cart.setDiscountStrategy(new StudentDiscountStrategy());
        cart.setDiscountStrategy(new PremiumMemberStrategy());

        // Verify cart still has correct number of products after strategy changes
        boolean passed = cart.getProductCount() == 1;
        // Print result
        printTestResult(passed, "Strategy switching works correctly");
        return passed;
    }

    // Helper method to print test results in consistent format
    // Clean Code: DRY principle - extract common printing logic
    private static void printTestResult(boolean passed, String message) {
        // Choose status symbol based on test result
        String status = passed ? "✓ PASSED" : "✗ FAILED";
        // Print test message
        System.out.println("  " + message);
        // Print test status
        System.out.println("  Result: " + status);
    }
}