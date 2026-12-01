
package com.library.inventory;

import com.library.inventory.model.Book;
import com.library.inventory.service.BookService;

import java.util.Scanner;

// Main class: Entry point of our application.
public class Main {

    public static void main(String[] args) {

        // Scanner takes input from the user.
        Scanner scanner = new Scanner(System.in);

        // Creating BookService object.
        BookService bookService = new BookService();

        int choice;

        // Menu repeats until the user selects Exit.
        while (true) {

            System.out.println("\n===== LIBRARY BOOK INVENTORY =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ISBN");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Search Book by Title");
            System.out.println("7. Search Book by Author");
            System.out.println("8. Total Number of Books");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    // Add a new book.
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author name: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Enter publication year: ");

                    try {
                        int year = Integer.parseInt(scanner.nextLine());

                        Book book = new Book(title, author, isbn, year);
                        bookService.addBook(book);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid publication year!");
                    }
                    break;

                case 2:
                    // Display all books.
                    bookService.displayBooks();
                    break;

                case 3:
                    // Search for a book using ISBN.
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = scanner.nextLine();

                    Book foundBook = bookService.searchBook(searchIsbn);

                    if (foundBook != null) {
                        System.out.println("Book found:");
                        System.out.println(foundBook);
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    // Update book information, including ISBN.
                    System.out.print("Enter current ISBN of the book: ");
                    String updateIsbn = scanner.nextLine();

                    System.out.print("Enter new title: ");
                    String newTitle = scanner.nextLine();

                    System.out.print("Enter new author: ");
                    String newAuthor = scanner.nextLine();

                    System.out.print("Enter new ISBN: ");
                    String newIsbn = scanner.nextLine();

                    System.out.print("Enter new publication year: ");

                    try {
                        int newYear = Integer.parseInt(scanner.nextLine());

                        bookService.updateBook(
                                updateIsbn,
                                newTitle,
                                newAuthor,
                                newIsbn,
                                newYear
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid publication year!");
                    }
                    break;

                case 5:
                    // Delete a book.
                    System.out.print("Enter ISBN of the book to delete: ");
                    String deleteIsbn = scanner.nextLine();

                    bookService.deleteBook(deleteIsbn);
                    break;

                case 6:
                    // Search books by title.
                    System.out.print("Enter book title: ");
                    String searchTitle = scanner.nextLine();

                    bookService.searchByTitle(searchTitle);
                    break;

                case 7:
                    // Search books by author.
                    System.out.print("Enter author name: ");
                    String searchAuthor = scanner.nextLine();

                    bookService.searchByAuthor(searchAuthor);
                    break;

                case 8:
                    // Display total number of books.
                    System.out.println("Total books: " + bookService.getTotalBooks());
                    break;

                case 9:
                    System.out.println("Thank you for using Library Book Inventory!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1 to 9.");
            }
        }
    }
}
