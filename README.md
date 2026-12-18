# Library Management System (Java)

## About the Project
The Library Management System is a simple console-based Java application that allows users to manage books in a library. It provides options to add, view, search, and delete books, along with calculating overdue fines based on the book's return date.

## Features
- **View Books:** Display all available books.
- **Search Books:** Search by ISBN, title, or author.
- **Add Books:** Add new books with ISBN, title, and author.
- **Delete Books:** Remove books using their ISBN.
- **Calculate Overdue Fine:** Calculate fines based on the number of overdue days.
- **Input Validation:** Check empty book details and validate date formats.
- **Duplicate ISBN Check:** Prevent adding books with an existing ISBN.

## Technologies Used
- Java
- Java Collections Framework (`ArrayList`, `List`)
- Java Date and Time API (`LocalDate`, `DateTimeFormatter`, `ChronoUnit`)
- Exception Handling
- Scanner Class

## Concepts Used
- Object-Oriented Programming (OOP)
- Abstraction
- Inheritance
- Method Overriding
- Encapsulation
- ArrayList and Collections
- Exception Handling
- Date and Time Handling

## Default Books
The application starts with three sample books:

| ISBN | Title | Author |
|---|---|---|
| 101 | GodFather | Paulo Coelho |
| 102 | Wings of Fire | A. P. J. Abdul Kalam |
| 103 | Pride and Prejudice | Jane Austen |

## Fine Calculation
The system calculates overdue fines at a rate of **₹5 per day**.

**Formula:**

`Total Fine = Overdue Days × ₹5`

The user enters the due date and return date in `dd-MM-yyyy` format.

## How to Run the Project

1. Clone or download this repository.
2. Open the project in Eclipse or another Java IDE.
3. Make sure Java is installed.
4. Run the `main12.java` file.
5. Choose an option from the Library Menu.

## Library Menu

```text
=== Library Menu ===
1. View books
2. Search books
3. Delete a book
4. Add a book
5. Calculate overdue fine
6. Exit
Choose an option:
```

## Project Type
Console-Based Java Application

## Data Storage
The application uses an `ArrayList` to store books during program execution. Book records are not permanently stored in a database or file.

## Author
**Pranav Deo**

## License
This project is created for educational and learning purposes.
