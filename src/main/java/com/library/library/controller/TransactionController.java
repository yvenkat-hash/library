package com.library.library.controller;

import com.library.library.entity.LibraryTransactions;
import com.library.library.model.IssueRequest;
import com.library.library.service.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/library")
public class TransactionController {

    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

    @Autowired
    private TransactionService transactionService;

    // ✅ Issue book to student
    // URL → POST http://localhost:8080/api/v1/library/transactions/issue
    @PostMapping("/transactions/issue")
    public ResponseEntity<Map<String, Object>> issueBook(
            @RequestBody IssueRequest request) {
        log.info("REQUEST: Issue book {} to student {}",
                request.getBookId(), request.getStudentId());

        LibraryTransactions transaction = transactionService.issueBook(request);

        Map<String, Object> response = new HashMap<>();
        response.put("message",       "Book issued successfully");
        response.put("transactionId", transaction.getTransactionId());
        response.put("studentName",   transaction.getStudent().getStudentName());
        response.put("bookTitle",     transaction.getBooks().getTitle());
        response.put("issueDate",     transaction.getIssueDate());
        response.put("dueDate",       transaction.getDueDate());


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("X-Transaction-Id",
                        String.valueOf(transaction.getTransactionId()))
                .header("X-Message", "Book issued successfully")
                .body(response);
    }

    // ✅ Return book
    // URL → PUT http://localhost:8080/api/v1/library/transactions/return/1
    @PutMapping("/transactions/return/{transactionId}")
    public ResponseEntity<Map<String, Object>> returnBook(
            @PathVariable Long transactionId) {
        log.info("REQUEST: Return book for transaction: {}", transactionId);

        LibraryTransactions transaction = transactionService.returnBook(transactionId);

        Map<String, Object> response = new HashMap<>();
        response.put("message",       "Book returned successfully");
        response.put("transactionId", transaction.getTransactionId());
        response.put("studentName",   transaction.getStudent().getStudentName());
        response.put("bookTitle",     transaction.getBooks().getTitle());
        response.put("returnDate",    transaction.getReturnDate());
        response.put("fineAmount",    transaction.getFineAmount());


        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Fine-Amount",
                        String.valueOf(transaction.getFineAmount()))
                .header("X-Message", "Book returned successfully")
                .body(response);
    }

    // ✅ GET all transactions
    // URL → GET http://localhost:8080/api/v1/library/transactions
    @GetMapping("/transactions")
    public ResponseEntity<Map<String, Object>> getAllTransactions() {
        log.info("REQUEST: Get all transactions");

        List<LibraryTransactions> transactions =
                transactionService.getAllTransactions();

        Map<String, Object> response = new HashMap<>();
        response.put("message",    "All transactions");
        response.put("totalCount", transactions.size());
        response.put("data",       transactions);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Total-Count", String.valueOf(transactions.size()))
                .body(response);
    }

    // ✅ GET transaction by ID
    // URL → GET http://localhost:8080/api/v1/library/transactions/1
    @GetMapping("/transactions/{id}")
    public ResponseEntity<Map<String, Object>> getTransactionById(
            @PathVariable Long id) {
        log.info("REQUEST: Get transaction by id: {}", id);

        LibraryTransactions transaction =
                transactionService.getTransactionById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Transaction found");
        response.put("data",    transaction);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Transaction-Id", String.valueOf(transaction.getTransactionId()))
                .body(response);
    }

    // ✅ GET transactions by student
    // URL → GET http://localhost:8080/api/v1/library/transactions/student/1
    @GetMapping("/transactions/student/{studentId}")
    public ResponseEntity<Map<String, Object>> getTransactionsByStudent(
            @PathVariable Long studentId) {
        log.info("REQUEST: Get transactions for student: {}", studentId);

        List<LibraryTransactions> transactions =
                transactionService.getTransactionsByStudent(studentId);

        Map<String, Object> response = new HashMap<>();
        response.put("message",    "Transactions for student: " + studentId);
        response.put("totalCount", transactions.size());
        response.put("data",       transactions);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Total-Count", String.valueOf(transactions.size()))
                .body(response);
    }

    // ✅ GET transactions by book
    // URL → GET http://localhost:8080/api/v1/library/transactions/book/1
    @GetMapping("/transactions/book/{bookId}")
    public ResponseEntity<Map<String, Object>> getTransactionsByBook(
            @PathVariable Long bookId) {
        log.info("REQUEST: Get transactions for book: {}", bookId);

        List<LibraryTransactions> transactions =
                transactionService.getTransactionsByBook(bookId);

        Map<String, Object> response = new HashMap<>();
        response.put("message",    "Transactions for book: " + bookId);
        response.put("totalCount", transactions.size());
        response.put("data",       transactions);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Total-Count", String.valueOf(transactions.size()))
                .body(response);
    }

    // ✅ GET active transactions
    // URL → GET http://localhost:8080/api/v1/library/transactions/active
    @GetMapping("/transactions/active")
    public ResponseEntity<Map<String, Object>> getActiveTransactions() {
        log.info("REQUEST: Get active transactions");

        List<LibraryTransactions> transactions =
                transactionService.getActiveTransactions();

        Map<String, Object> response = new HashMap<>();
        response.put("message",    "Active transactions");
        response.put("totalCount", transactions.size());
        response.put("data",       transactions);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Total-Count", String.valueOf(transactions.size()))
                .body(response);
    }
}