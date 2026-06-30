class Vehicle {

    private String brand;
    protected int speed;
    String fuelType;

    // Default constructor
    Vehicle() {
        brand = "b";
        speed = 0;
        fuelType = "f";
    }

    // Parameterized constructor
    Vehicle(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void setDetails(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println();
    }
}

public class MainVehicle {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle();
        v1.displayDetails();

        Vehicle v2 = new Vehicle("Toyota", 120, "Diesel");
        v2.displayDetails();

        Vehicle v3 = new Vehicle();
        v3.setDetails("Honda", 100, "Petrol");
        v3.displayDetails();
    }
}