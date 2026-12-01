
package com.library.inventory.service;

import com.library.inventory.model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest {

    @Test
    void testAddBook() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                2008
        );

        // Act
        bookService.addBook(book);

        // Assert
        assertEquals(1, bookService.getTotalBooks());
    }

    @Test
    void testGetTotalBooks() {

        // Arrange
        BookService bookService = new BookService();

        // Act
        bookService.addBook(new Book("Clean Code", "Robert C. Martin", "111", 2008));
        bookService.addBook(new Book("Java", "James Gosling", "222", 1995));
        bookService.addBook(new Book("Python", "Guido van Rossum", "333", 1991));

        // Assert
        assertEquals(3, bookService.getTotalBooks());
    }

    @Test
    void testDuplicateISBN() {

        // Arrange
        BookService bookService = new BookService();

        Book firstBook = new Book(
                "Clean Code",
                "Robert C. Martin",
                "111",
                2008
        );

        Book duplicateBook = new Book(
                "Clean Code Second Copy",
                "Robert C. Martin",
                "111",
                2010
        );

        // Act
        bookService.addBook(firstBook);
        bookService.addBook(duplicateBook);

        // Assert
        assertEquals(1, bookService.getTotalBooks());
    }

    @Test
    void testDeleteBook() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "Clean Code",
                "Robert C. Martin",
                "111",
                2008
        );

        // Act
        bookService.addBook(book);
        bookService.deleteBook("111");

        // Assert
        assertEquals(0, bookService.getTotalBooks());
    }

    @Test
    void testSearchBook() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "Clean Code",
                "Robert C. Martin",
                "111",
                2008
        );

        // Act
        bookService.addBook(book);

        Book result = bookService.searchBook("111");

        // Assert
        assertNotNull(result);
        assertEquals("Clean Code", result.getTitle());    }

    @Test
    void testSearchBookNotFound() {

        // Arrange
        BookService bookService = new BookService();

        // Act
        Book result = bookService.searchBook("999");

        // Assert
        assertNull(result);
    }

    @Test
    void testUpdateBook() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "Clean Code",
                "Robert C. Martin",
                "111",
                2008
        );

        // Act
        bookService.addBook(book);

        boolean result = bookService.updateBook(
                "111",
                "Clean Code Updated",
                "Robert C. Martin",
                "222",
                2010
        );

        // Assert
        assertTrue(result);
        assertEquals("Clean Code Updated",
                bookService.searchBook("222").getTitle());
    }

    @Test
    void testUpdateBookNotFound() {

        // Arrange
        BookService bookService = new BookService();

        // Act
        boolean result = bookService.updateBook(
                "999",
                "New Book",
                "Unknown Author",
                "888",
                2020
        );

        // Assert
        assertFalse(result);
    }

    @Test
    void testAddBookWithEmptyTitle() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "",
                "Robert C. Martin",
                "111",
                2008
        );

        // Act
        bookService.addBook(book);

        // Assert
        assertEquals(0, bookService.getTotalBooks());
    }

    @Test
    void testAddBookWithInvalidYear() {

        // Arrange
        BookService bookService = new BookService();

        Book book = new Book(
                "Clean Code",
                "Robert C. Martin",
                "111",
                0
        );

        // Act
        bookService.addBook(book);

        // Assert
        assertEquals(0, bookService.getTotalBooks());
    }
}
