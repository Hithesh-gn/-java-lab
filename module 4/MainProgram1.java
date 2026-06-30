class Book {
    String title;
    double price;


    Book() {
        this.title = "Standard Notebook";
        this.price = 2.50;
    }

    Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Book Price: $" + price);
    }
}

public class MainProgram1 {
    public static void main(String[] args) {

        Book b1 = new Book();


        Book b2 = new Book("The Great Gatsby", 15.99);

        b1.displayDetails();
        System.out.println("--------------------");
        b2.displayDetails();
    }
}