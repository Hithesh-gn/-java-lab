public class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    // Default constructor
    Product() {
        this(101);
    }

    // Constructor with Product ID
    Product(int productId) {
        this(productId, "Laptop");
    }

    // Constructor with Product ID and Name
    Product(int productId, String productName) {
        this(productId, productName, 50000.0);
    }

    // Constructor with Product ID, Name, and Price
    Product(int productId, String productName, double price) {
        this(productId, productName, price, 2);
    }

    // Constructor with all details
    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total cost
    double calculateTotalCost() {
        return price * quantity;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price per Item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotalCost());
    }

    public static void main(String[] args) {
        Product p = new Product();
        p.display();
    }
}