class Shape {
    void draw() {
        System.out.println("Drawing a Shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle1 extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Rectangle1");
    }
}

class Triangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Triangle");
    }
}

public class RuntimePolymorphismDemo {
    public static void main(String[] args) {

        // Superclass reference
        Shape s;

        s = new Circle();
        s.draw();

        s = new Rectangle1();
        s.draw();

        s = new Triangle();
        s.draw();
    }
}