package com.library.library.service;

import com.library.library.entity.*;
import com.library.library.exception.BadRequestException;
import com.library.library.exception.BookNotFoundException;
import com.library.library.exception.StudentNotFoundException;
import com.library.library.model.IssueRequest;
import com.library.library.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BooksRepository booksRepository;

    @Autowired
    private StaffRepository staffRepository;

    // ✅ Issue book to student
    public LibraryTransactions issueBook(IssueRequest request) {
        log.info("Issuing book {} to student {}", request.getBookId(), request.getStudentId());

        // Step 1 — Find student
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new StudentNotFoundException(request.getStudentId()));

        // Step 2 — Check student is active
        if (!student.getStatus().equals("ACTIVE")) {
            throw new BadRequestException(
                    "Student is " + student.getStatus() + " — cannot borrow books");
        }

        // Step 3 — Find book
        Books book = booksRepository.findById(request.getBookId())
                .orElseThrow(() -> new BookNotFoundException(request.getBookId()));

        // Step 4 — Check book is available
        if (book.getAvailableCopies() <= 0) {
            throw new BadRequestException(
                    "Book is not available: " + book.getTitle());
        }

        // Step 5 — Find staff
        Staff staff = staffRepository.findById(request.getStaffId())
                .orElseThrow(() -> new BadRequestException(
                        "Staff not found with id: " + request.getStaffId()));

        // Step 6 — Create transaction
        LibraryTransactions transaction = new LibraryTransactions();
        transaction.setStudent(student);
        transaction.setBooks(book);
        transaction.setStaff(staff);
        transaction.setIssueDate(LocalDate.now());
        transaction.setDueDate(LocalDate.now().plusDays(14)); // 14 days to return
        transaction.setFineAmount(0.0);


        // Step 7 — Decrement available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        booksRepository.save(book);
        log.info("Available copies decremented for book: {} {}", book.getTitle());

        // Step 8 — Save transaction
        LibraryTransactions saved = transactionRepository.save(transaction);
        log.info("Book issued successfully. Transaction ID: {} | Books copies available {}| Books copies available {}",
                saved.getTransactionId(),
        saved.getBooks().getBookId(),
        saved .getBooks().getAvailableCopies());
        return saved;
    }

    // ✅ Return book
    public LibraryTransactions returnBook(Long transactionId) {
        log.info("Returning book for transaction: {}", transactionId);

        // Find transaction
        LibraryTransactions transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new BadRequestException(
                        "Transaction not found with id: " + transactionId));

        // Check already returned

        // Calculate fine
        LocalDate today = LocalDate.now();
        if (today.isAfter(transaction.getDueDate())) {
            long daysOverdue = transaction.getDueDate().until(today).getDays();
            double fine = daysOverdue * 1.0; // $1 per day
            transaction.setFineAmount(fine);
            log.warn("Fine calculated: ${} for {} days overdue", fine, daysOverdue);
        }

        // Update transaction
        transaction.setReturnDate(today);
        //transaction.setStatus("RETURNED");

        // Increment available copies
        Books book = transaction.getBooks();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        booksRepository.save(book);
        log.info("Available copies incremented for book: {}", book.getTitle());

        LibraryTransactions saved = transactionRepository.save(transaction);
        log.info("Book returned successfully. Transaction ID: {}", saved.getTransactionId());
        return saved;
    }

    // Get all transactions
    public List<LibraryTransactions> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Get transaction by ID
    public LibraryTransactions getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(
                        "Transaction not found with id: " + id));
    }

    // Get transactions by student
    public List<LibraryTransactions> getTransactionsByStudent(Long studentId) {
        return transactionRepository.findByStudentStudentId(studentId);
    }

    public List<LibraryTransactions> getTransactionsByBook(Long bookId) {
        return transactionRepository.findByBookId(bookId);
    }


    // Get active transactions
    public List<LibraryTransactions> getActiveTransactions() {
        return transactionRepository.findByStatus("ISSUED");
    }
}