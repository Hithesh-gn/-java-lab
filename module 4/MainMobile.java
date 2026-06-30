class Mobile {

    String brand;
    String model;
    double price;

    // Constructor with 3 parameters
    Mobile(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }

    // Constructor with default price
    Mobile(String b, String m) {
        brand = b;
        model = m;
        price = 10000;
    }

    void displayMobile() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class MainMobile {
    public static void main(String[] args) {

        Mobile m1 = new Mobile("Samsung", "S23", 75000);
        Mobile m2 = new Mobile("Realme", "Narzo");

        m1.displayMobile();
        m2.displayMobile();
    }
}