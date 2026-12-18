class Book {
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
        System.out.println("Book ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: $" + price);
    }

    boolean search(int searchId) {
        return this.bookId == searchId;
    }

    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    Book getCostlierBook(Book otherBook) {
        if (this.price > otherBook.price) {
            return this;
        } else {
            return otherBook;
        }
    }
}

public class Book {
    public static void main(String[] args) {
        Book b1 = new Book(101, "The Alchemist", "Paulo Coelho", 14.99);
        Book b2 = new Book(102, "Clean Code", "Robert C. Martin", 35.50);
        Book b3 = new Book(103, "1984", "George Orwell", 12.00);

        Book[] library = {b1, b2, b3};

        System.out.println("--- Book Details ---");
        for (Book b : library) {
            b.display();
        }

        System.out.println("\nTotal Books Created: " + Book.totalBooks);

        System.out.println("\n--- Searching by ID (102) ---");
        for (Book b : library) {
            if (b.search(102)) {
                System.out.print("Found: ");
                b.display();
            }
        }

        System.out.println("\n--- Searching by Title (1984) ---");
        for (Book b : library) {
            if (b.search("1984")) {
                System.out.print("Found: ");
                b.display();
            }
        }

        System.out.println("\n--- Comparing Prices (b1 vs b2) ---");
        Book costlier = b1.getCostlierBook(b2);
        System.out.print("Costlier Book: ");
        costlier.display();
    }
}
