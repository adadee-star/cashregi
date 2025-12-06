import java.util.ArrayList;
import java.util.List;

// Item class to represent products in the cash register
class Item {
    private String name;
    private double price;
    private int quantity;

    // Constructor
    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Calculate total cost for this item
    public double getTotalCost() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f x %d = $%.2f", name, price, quantity, getTotalCost());
    }
}

// CashRegister class to manage transactions
class CashRegister {
    private List<Item> items;
    private double totalAmount;
    private double cashGiven;
    private double change;

    // Constructor
    public CashRegister() {
        this.items = new ArrayList<>();
        this.totalAmount = 0.0;
        this.cashGiven = 0.0;
        this.change = 0.0;
    }

    // Method to add an item to the cart
    public void addItem(Item item) {
        items.add(item);
        updateTotal();
        System.out.println("✓ Added: " + item.getName());
    }

    // Method to remove an item from the cart
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            System.out.println("✓ Removed: " + items.get(index).getName());
            items.remove(index);
            updateTotal();
        } else {
            System.out.println("Invalid item index!");
        }
    }

    // Method to update total amount
    private void updateTotal() {
        totalAmount = 0.0;
        for (Item item : items) {
            totalAmount += item.getTotalCost();
        }
    }

    // Method to display all items in cart
    public void displayCart() {
        System.out.println("\n========== SHOPPING CART ==========");
        if (items.isEmpty()) {
            System.out.println("Cart is empty!");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println(i + ". " + items.get(i));
            }
        }
        System.out.println("===================================");
    }

    // Method to process payment
    public void processPayment(double amountGiven) {
        this.cashGiven = amountGiven;
        if (cashGiven < totalAmount) {
            System.out.println("Insufficient payment! Need $" + (totalAmount - cashGiven));
            return;
        }
        this.change = calculateChange();
        printReceipt();
        clearCart();
    }

    // Method to calculate change
    private double calculateChange() {
        return cashGiven - totalAmount;
    }

    // Method to print receipt
    private void printReceipt() {
        System.out.println("\n=============== RECEIPT ===============");
        System.out.println("Item Details:");
        for (Item item : items) {
            System.out.println("  " + item);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Subtotal: $%.2f%n", totalAmount);
        System.out.printf("Cash Given: $%.2f%n", cashGiven);
        System.out.printf("Change: $%.2f%n", change);
        System.out.println("=======================================\n");
    }

    // Method to clear cart
    private void clearCart() {
        items.clear();
        totalAmount = 0.0;
        cashGiven = 0.0;
        change = 0.0;
    }

    // Method to get total amount
    public double getTotal() {
        return totalAmount;
    }

    // Method to get number of items
    public int getItemCount() {
        return items.size();
    }

    // Method to display summary
    public void displaySummary() {
        System.out.println("\n========= TRANSACTION SUMMARY =========");
        System.out.printf("Total Items: %d%n", getItemCount());
        System.out.printf("Total Amount: $%.2f%n", getTotal());
        System.out.printf("Cash Given: $%.2f%n", cashGiven);
        System.out.printf("Change: $%.2f%n", change);
        System.out.println("========================================\n");
    }
}

// Main class to demonstrate the cash register
public class cashregi {
    public static void main(String[] args) {
        // Create a new cash register instance
        CashRegister register = new CashRegister();

        // Create items and add them to the register
        Item item1 = new Item("Apple", 1.50, 3);
        Item item2 = new Item("Bread", 2.99, 2);
        Item item3 = new Item("Milk", 3.49, 1);
        Item item4 = new Item("Eggs", 4.99, 1);

        // Add items to cart
        register.addItem(item1);
        register.addItem(item2);
        register.addItem(item3);
        register.addItem(item4);

        // Display cart
        register.displayCart();

        // Process payment
        double amountGiven = 25.00;
        System.out.printf("Customer pays: $%.2f%n", amountGiven);
        register.processPayment(amountGiven);

        // Display summary
        register.displaySummary();

        // Demonstrate another transaction
        System.out.println("\n===== STARTING NEW TRANSACTION =====\n");

        // Add new items
        Item item5 = new Item("Coffee", 5.50, 2);
        Item item6 = new Item("Sandwich", 7.99, 1);

        register.addItem(item5);
        register.addItem(item6);

        register.displayCart();

        double amountGiven2 = 20.00;
        System.out.printf("Customer pays: $%.2f%n", amountGiven2);
        register.processPayment(amountGiven2);

        register.displaySummary();
    }
}
