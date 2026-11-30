
package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import com.example.library.exception.BookNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get book by ID
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + id
                        )
                );
    }

    // Get all books
    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }

    // Add book
    public Book addBook(Book book) {

        book.setId(null);

        return bookRepository.save(book);
    }

    // Update book
    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublishedYear(updatedBook.getPublishedYear());

        return bookRepository.save(existingBook);
    }

    // Delete book
    public void deleteBook(Long id) {

        Book existingBook = getBookById(id);

        bookRepository.delete(existingBook);
    }

    // Copy book
    public Book copyBook(Long id) {

        Book existingBook = getBookById(id);

        Book copiedBook = Book.builder()
                .title(existingBook.getTitle())
                .author(existingBook.getAuthor())
                .isbn(existingBook.getIsbn())
                .publishedYear(existingBook.getPublishedYear())
                .build();

        return bookRepository.save(copiedBook);
    }
}
