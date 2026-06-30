abstract class LibraryItem {
    String title;

    LibraryItem(String title) {
        this.title = title;
    }

    abstract void issueItem();
    abstract void returnItem();
}

class Book1 extends LibraryItem {

    Book1(String title) {
        super(title);
    }

    @Override
    void issueItem() {
        System.out.println("Book1 \"" + title + "\" has been issued.");
    }

    @Override
    void returnItem() {
        System.out.println("Book1 \"" + title + "\" has been returned.");
    }
}


class Magazine extends LibraryItem {

    Magazine(String title) {
        super(title);
    }

    void issueItem() {
        System.out.println("Magazine \"" + title + "\" has been issued.");
    }

    void returnItem() {
        System.out.println("Magazine \"" + title + "\" has been returned.");
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Book1 book1 = new Book1("Java Programming");
        Magazine magazine = new Magazine("Science Today");

        book1.issueItem();
        book1.returnItem();

        magazine.issueItem();
        magazine.returnItem();
    }
}