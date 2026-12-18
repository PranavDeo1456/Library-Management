import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class LibraryItem {
    private final String isbn;
    private final String title;
    private final String author;

    LibraryItem(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    String getIsbn() {
        return isbn;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }

    abstract void displayDetails();
}

class Book extends LibraryItem {
    Book(String isbn, String title, String author) {
        super(isbn, title, author);
    }

    @Override
    void displayDetails() {
        System.out.println("ISBN: " + getIsbn()
                + " | Title: " + getTitle()
                + " | Author: " + getAuthor());
    }
}

class Library {
    private final List<LibraryItem> books = new ArrayList<>();

    Library() {
        books.add(new Book("101", "GodFather", "Paulo Coelho"));
        books.add(new Book("102", "Wings of Fire", "A. P. J. Abdul Kalam"));
        books.add(new Book("103", "Pride and Prejudice", "Jane Austen"));
    }

    void addBook(Book book) {
        if (findByIsbn(book.getIsbn()) != null) {
            System.out.println("A book with that ISBN already exists.");
            return;
        }
        books.add(book);
        System.out.println("Book added.");
    }

    void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (LibraryItem book : books) {
            book.displayDetails();
        }
    }

    void searchBooks(String query) {
        String searchText = query.trim().toLowerCase();
        boolean found = false;
        for (LibraryItem book : books) {
            if (book.getTitle().toLowerCase().contains(searchText)
                    || book.getAuthor().toLowerCase().contains(searchText)
                    || book.getIsbn().toLowerCase().contains(searchText)) {
                book.displayDetails();
                found = true;
            }
        }
        try{
            if (!found) {
                throw new Exception("No matching books found.");
            }
        } catch (Exception e) {
            System.out.println("Exception occured: " + e.getMessage());
        }
        
        }
    

    void deleteBook(String isbn) {
        LibraryItem book = findByIsbn(isbn.trim());
       try{
    
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        books.remove(book);
        System.out.println("Book deleted.");
    }
    catch(Exception e){
            System.out.println("Exception occured: " + e.getMessage());
        }
    }


    private LibraryItem findByIsbn(String isbn) {
        for (LibraryItem book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                return book;
            }
        }
        return null;
    }
}

public class main12 {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);
    private static final double DAILY_FINE = 5.0;

    public static void main(String[] args) {
        Library library = new Library();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                showMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        library.viewBooks();
                        break;
                    case "2":
                        System.out.print("Enter title, author, or ISBN to search: ");
                        library.searchBooks(scanner.nextLine());
                        break;
                    case "3":
                        System.out.print("Enter ISBN of the book to delete: ");
                        library.deleteBook(scanner.nextLine());
                        break;
                    case "4":
                        addBook(scanner, library);
                        break;
                    case "5":
                        calculateFine(scanner);
                        break;
                    case "6":
                        running = false;
                        System.out.println("Goodbye.");
                        break;
                    default:
                        System.out.println("Invalid choice. Enter a number from 1 to 6.");
                }
                System.out.println();
            }
        }
    }

    private static void showMenu() {
        System.out.println("=== Library Menu ===");
        System.out.println("1. View books");
        System.out.println("2. Search books");
        System.out.println("3. Delete a book");
        System.out.println("4. Add a book");
        System.out.println("5. Calculate overdue fine");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addBook(Scanner scanner, Library library) {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();

        if (isbn.isEmpty() || title.isEmpty() || author.isEmpty()) {
            System.out.println("ISBN, title, and author cannot be empty.");
            return;
        }
        library.addBook(new Book(isbn, title, author));
    }

    private static void calculateFine(Scanner scanner) {
        try {
            System.out.print("Enter Due Date (dd-MM-yyyy): ");
            LocalDate dueDate = LocalDate.parse(scanner.nextLine().trim(), DATE_FORMAT);

            System.out.print("Enter Return Date (dd-MM-yyyy): ");
            LocalDate returnDate = LocalDate.parse(scanner.nextLine().trim(), DATE_FORMAT);

            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            if (overdueDays > 0) {
                double totalFine = overdueDays * DAILY_FINE;
                System.out.println("Overdue by: " + overdueDays + " days");
                System.out.println("Total Dues: ₹" + totalFine);
            } else {
                System.out.println("Book returned on time. Total Dues: ₹0.0");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Enter a valid date as dd-MM-yyyy (e.g., 27-11-2026).");
        }
    }
}
