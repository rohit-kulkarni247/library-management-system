package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Constructor Injection
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get book by ID
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Book not found with ID: " + id
                        )
                );
    }

    // Get all books
    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }

    // Add a new book
    public Book addBook(Book book) {

        book.setId(null);

        return bookRepository.save(book);
    }

    // Update an existing book
    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublishedYear(updatedBook.getPublishedYear());

        return bookRepository.save(existingBook);
    }

    // Delete a book
    public void deleteBook(Long id) {

        Book existingBook = getBookById(id);

        bookRepository.delete(existingBook);
    }

    // Copy an existing book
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

