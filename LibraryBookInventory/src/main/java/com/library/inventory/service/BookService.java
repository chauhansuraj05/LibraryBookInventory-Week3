
package com.library.inventory.service;

import com.library.inventory.model.Book;
import java.util.ArrayList;
import java.util.List;
import java.time.Year;

public class BookService {

    private final List<Book> books = new ArrayList<>();

    // Checks whether book information is valid.
    private boolean isValidBook(String title, String author,
                                String isbn, int year) {

        if (title == null || title.isBlank()
                || author == null || author.isBlank()
                || isbn == null || isbn.isBlank()) {
            System.out.println("Error: Book details cannot be empty!");
            return false;
        }

        if (year <= 0 || year > Year.now().getValue()) {
            System.out.println("Error: Invalid publication year!");
            return false;
        }

        return true;
    }

    // CREATE: Add a new book.
    public void addBook(Book book) {

        if (!isValidBook(book.getTitle(), book.getAuthor(),
                book.getIsbn(), book.getPublicationYear())) {
            return;
        }

        if (searchBook(book.getIsbn()) != null) {
            System.out.println("Error: ISBN already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // READ: Display all books in a formatted table.
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n======================= BOOK INVENTORY =======================");
        System.out.printf("%-25s %-20s %-18s %-10s%n",
                "TITLE", "AUTHOR", "ISBN", "YEAR");

        System.out.println("--------------------------------------------------------------------------");

        for (Book book : books) {
            System.out.printf("%-25s %-20s %-18s %-10d%n",
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getPublicationYear());
        }

        System.out.println("--------------------------------------------------------------------------");
    }


    // SEARCH: Find a book using ISBN.
    public Book searchBook(String isbn) {

        if (isbn == null || isbn.isBlank()) {
            return null;
        }

        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                return book;
            }
        }

        return null;
    }

    // UPDATE: Update book details, including ISBN.
    public boolean updateBook(String isbn, String title,
                              String author, String newIsbn, int year) {

        Book book = searchBook(isbn);

        if (book == null) {
            System.out.println("Book not found!");
            return false;
        }

        if (!isValidBook(title, author, newIsbn, year)) {
            return false;
        }

        // Prevent duplicate ISBNs when updating.
        Book existingBook = searchBook(newIsbn);

        if (existingBook != null && existingBook != book) {
            System.out.println("Error: ISBN already exists!");
            return false;
        }

        book.setTitle(title.trim());
        book.setAuthor(author.trim());
        book.setIsbn(newIsbn.trim());
        book.setPublicationYear(year);

        System.out.println("Book updated successfully!");
        return true;
    }

    // DELETE: Remove a book using ISBN.
    public boolean deleteBook(String isbn) {

        Book book = searchBook(isbn);

        if (book != null) {
            books.remove(book);
            System.out.println("Book deleted successfully!");
            return true;
        }

        System.out.println("Book not found!");
        return false;
    }

    // Search books by title.
    public void searchByTitle(String title) {

        if (title == null || title.isBlank()) {
            System.out.println("Please enter a book title!");
            return;
        }

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found with this title.");
        }
    }

    // Search books by author.
    public void searchByAuthor(String author) {

        if (author == null || author.isBlank()) {
            System.out.println("Please enter an author name!");
            return;
        }

        boolean found = false;

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author.trim())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found by this author.");
        }
    }

    // Returns the total number of books.
    public int getTotalBooks() {
        return books.size();
    }
}
