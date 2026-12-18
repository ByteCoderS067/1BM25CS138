public class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Price: Rs. " + price);
    }

    // Overloaded search methods
    boolean search(int searchId) {
        return this.bookId == searchId;
    }

    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    // Compare price using object as parameter
    Book getCostlierBook(Book other) {
        if (this.price > other.price) {
            return this;
        } else {
            return other;
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book(101, "Let Us C", "Yashavant Kanetkar", 350.0);
        Book b2 = new Book(102, "Java Complete Reference", "Herbert Schildt", 650.0);
        Book b3 = new Book(103, "Data Structures", "Narasimha Karumanchi", 499.0);

        Book[] books = { b1, b2, b3 };

        System.out.println("Library Books:");
        for (int i = 0; i < books.length; i++) {
            books[i].display();
        }

        System.out.println("\nTotal books added: " + Book.totalBooks);

        System.out.println("\nSearching for Book ID 102:");
        boolean found = false;
        for (Book b : books) {
            if (b.search(102)) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }

        System.out.println("\nSearching for Title 'Data Structures':");
        found = false;
        for (Book b : books) {
            if (b.search("Data Structures")) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }

        System.out.println("\nComparing b1 and b2:");
        Book costlier = b1.getCostlierBook(b2);
        System.out.print("Costlier book -> ");
        costlier.display();
    }
}
