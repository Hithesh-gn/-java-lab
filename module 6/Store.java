class Store {

    // Static Nested Class
    static class Product {
        int productId;
        String productName;
        double price;

        // Constructor
        Product(int productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        // Method to display product information
        void displayProduct() {
            System.out.println("Product ID   : " + productId);
            System.out.println("Product Name : " + productName);
            System.out.println("Price        : Rs." + price);
        }
    }

    public static void main(String[] args) {

        // Creating object of static nested class
        Product p1 = new Product(101, "Laptop", 55000.0);

        System.out.println("Product Information");
        System.out.println("-------------------");
        p1.displayProduct();
    }
}