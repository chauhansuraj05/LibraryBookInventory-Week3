# Library Book Inventory Management System

## Project Overview

The Library Book Inventory Management System is a Java-based console application developed to manage book records in a library.

It allows users to add, display, search, update, and delete book information. The application uses Java Collections (ArrayList) to store book records in memory.

## Features

- Add new books.
- Display all books in a formatted table.
- Search books using ISBN.
- Search books by title.
- Search books by author.
- Update book details, including ISBN.
- Delete book records.
- Display the total number of books.
- Validate user input.
- Handle invalid menu choices and publication year input.
- Prevent duplicate ISBN entries.

## Technologies Used

- Java 21
- Maven
- Java Collections Framework
- ArrayList
- IntelliJ IDEA

## Project Structure

```text
LibraryBookInventory/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── library/
│                   └── inventory/
│                       ├── Main.java
│                       │
│                       ├── model/
│                       │   └── Book.java
│                       │
│                       └── service/
│                           └── BookService.java
│
├── pom.xml
└── README.md
```

## Book Information

Each book contains the following information:

- Title
- Author
- ISBN
- Publication Year

## How to Run the Project

### Requirements

- JDK 21 or later
- IntelliJ IDEA
- Maven

### Using IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Open the `LibraryBookInventory` project.
3. Wait for Maven to load the project.
4. Navigate to `src/main/java/com/library/inventory/Main.java`.
5. Open `Main.java`.
6. Click the Run button.

### Compile Using Maven

Open the terminal in the project directory and execute:

```bash
mvn clean compile
```

## Application Menu

```text
===== LIBRARY BOOK INVENTORY =====

1. Add Book
2. Display All Books
3. Search Book by ISBN
4. Update Book
5. Delete Book
6. Search Book by Title
7. Search Book by Author
8. Total Number of Books
9. Exit
```

## Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- Methods
- Packages
- ArrayList
- List Interface
- Enhanced for loop
- Conditional Statements
- Switch Statement
- Exception Handling
- Input Validation
- String Methods
- Formatted Console Output

## Data Storage

The application currently uses an ArrayList to store book records in memory.

**Note:** Book records are not permanently saved. They are lost when the application is closed.

## Project Objective

The objective of this project is to understand Core Java programming concepts and implement CRUD (Create, Read, Update, Delete) operations through a menu-driven console application.

## Author

Developed as part of the Java Application Development internship assignment.
