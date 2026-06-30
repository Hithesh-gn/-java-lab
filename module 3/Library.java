class Library {

    // Static Nested Class
    static class Book {
        int bookId;
        String title;
        String author;

        // Constructor
        Book(int bookId, String title, String author) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
        }

        // Method to display book information
        void displayBook() {
            System.out.println("Book ID    : " + bookId);
            System.out.println("Title      : " + title);
            System.out.println("Author     : " + author);
        }
    }

    public static void main(String[] args) {

        // Creating object of static nested class
        Book b1 = new Book(101, "Java Programming", "James Gosling");

        System.out.println("Book Information");
        System.out.println("----------------");
        b1.displayBook();
    }
}