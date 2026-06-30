class Rectangle {
    int length;
    int width;

    // 1. Parameterized Constructor
    // Creates a rectangle with specific dimensions
    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    // 2. Copy Constructor
    // Takes an existing Rectangle object and copies its values
    Rectangle(Rectangle oldRectangle) {
        this.length = oldRectangle.length;
        this.width = oldRectangle.width;
    }

    void display() {
        System.out.println("Rectangle: " + length + " x " + width);
    }
}

public class CopyExample {
    public static void main(String[] args) {
        // Create the original object
        Rectangle rect1 = new Rectangle(10, 20);

        // Create a copy of rect1
        Rectangle rect2 = new Rectangle(rect1);

        System.out.println("Original Object:");
        rect1.display();

        System.out.println("---");

        System.out.println("Copied Object:");
        rect2.display();
    }
}