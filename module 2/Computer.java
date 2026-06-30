class Computer {

    // Static Nested Class
    static class Specification {
        String processor;
        int ram;
        int storage;

        // Constructor
        Specification(String processor, int ram, int storage) {
            this.processor = processor;
            this.ram = ram;
            this.storage = storage;
        }

        // Method to display hardware details
        void displaySpecification() {
            System.out.println("Processor : " + processor);
            System.out.println("RAM       : " + ram + " GB");
            System.out.println("Storage   : " + storage + " GB");
        }
    }

    public static void main(String[] args) {

        // Creating object of static nested class
        Specification spec = new Specification("Intel Core i7", 16, 512);

        System.out.println("Computer Hardware Configuration");
        System.out.println("-------------------------------");
        spec.displaySpecification();
    }
}