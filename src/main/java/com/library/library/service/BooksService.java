package com.library.library.service;

import com.library.library.entity.Books;
import com.library.library.exception.BadRequestException;
import com.library.library.exception.BookNotFoundException;
import com.library.library.repository.BooksRepository;

import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.util.List;


@Service
public class BooksService {

    private static final Logger log = LoggerFactory.getLogger(BooksService.class);

    @Autowired
    private BooksRepository booksRepository;


    // Get all books
    public List<Books> getAllBooks() {
        log.info("Fetching all books");
        return booksRepository.findAll();
    }

    // Get book by ID
    public Books getBooksById(Long id) {
        log.info("Fetching book with id: {}", id);
        return booksRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
// get books by Ismbn number

    public Books getBooksByIsbn(Long isbn) {
        log.info("Fetching book with id: {}", isbn);
        return booksRepository.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException(isbn));
    }


    //Add book
    public Books addBooks(Books book) {
        log.info("Adding new book: {}", book.getBookId());
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new BadRequestException("Books title cannot be empty");
        }
        if (booksRepository.existsByIsbn(book.getIsbn())) {
            throw new BadRequestException("ISBN already exists: " + book.getIsbn());
        }

        return booksRepository.save(book);
    }

    //✅ Update book
    public Books updateBooks(Long id, Books updatedBooks) {
        log.info("Updating book with id: {}", id);

        // Find existing book
        Books existing = booksRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        // Check ISBN not taken by another book
        if (!existing.getIsbn().equals(updatedBooks.getIsbn()) &&
                booksRepository.existsByIsbn(updatedBooks.getIsbn())) {
            throw new BadRequestException("ISBN already exists: " + updatedBooks.getIsbn());
        }
        Books saved = booksRepository.save(existing); // saves to DB returns updated object
        return saved;                                  // returns updated book to controller

    }

//        // Update fields
//        existing.setTitle(updatedBooks.getTitle());
//        existing.setAuthor(updatedBooks.getAuthor());
//        existing.setIsbn(updatedBooks.getIsbn());
//        existing.setCategory(updatedBooks.getCategory());
//        existing.setTotalCopies(updatedBooks.getTotalCopies());
//        existing.setAvailableCopies(updatedBooks.getAvailableCopies());
//        existing.setPublishedYear(updatedBooks.getPublishedYear());
//
//        Books saved = bookRepository.save(existing);
//        log.info("Books updated successfully: {}", saved.getTitle());
//        return saved;
//    }

    // Delete book


    public void deleteBooks(Long id) {
        log.warn("Deleting book with id: {}", id);
        if (!booksRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        booksRepository.deleteById(id);
    }

    // POST add book
// URL → POST http://localhost:8080/api/v1/library/books

}