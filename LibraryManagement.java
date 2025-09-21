import java.util.*;

class Book {
    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return "Book ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class LibraryManagement {
    private static HashMap<Integer, Book> library = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        if(library.containsKey(id)) {
            System.out.println("❌ Book ID already exists!");
            return;
        }
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Book book = new Book(id, title, author);
        library.put(id, book);
        System.out.println("✅ Book added successfully!");
    }

    public static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();
        if(library.remove(id) != null) {
            System.out.println("✅ Book removed successfully!");
        } else {
            System.out.println("❌ Book not found!");
        }
    }

    public static void searchBook() {
        System.out.print("Enter Book ID to search: ");
        int id = sc.nextInt();
        if(library.containsKey(id)) {
            System.out.println("🔎 Found: " + library.get(id));
        } else {
            System.out.println("❌ Book not found!");
        }
    }

    public static void displayBooks() {
        if(library.isEmpty()) {
            System.out.println("📂 No books in library.");
        } else {
            System.out.println("\n📚 Library Books:");
            for(Book book : library.values()) {
                System.out.println(book);
            }
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: addBook(); break;
                case 2: removeBook(); break;
                case 3: searchBook(); break;
                case 4: displayBooks(); break;
                case 5: System.out.println("👋 Exiting..."); break;
                default: System.out.println("❌ Invalid choice! Try again.");
            }
        } while(choice != 5);
    }
}
