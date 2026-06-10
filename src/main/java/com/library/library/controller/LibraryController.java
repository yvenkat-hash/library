package com.library.library.controller;

import com.library.library.entity.Books;
import com.library.library.entity.Student;
import com.library.library.service.BooksService;
import com.library.library.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
//@RequestMapping("/api/v1/library")
public class LibraryController {
    private final Logger log = LoggerFactory.getLogger(getClass());

    @Autowired
    private StudentService studentService;

    @Autowired
    private BooksService booksService;


    @GetMapping("/test")
    public String test() {
        return "Library System is Online!";
    }

    //pos student rescords
    @PostMapping("/student")
    public List<Student> createStudent(@RequestBody Student student) {


        return studentService.addStudent(student);
    }

    // get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("student ID", student.getStudentId().toString())
                .body(student);
    }

    //  get student by email
    @GetMapping("/students/email/{email}")
    public ResponseEntity<Student> getStudentByEmail(@PathVariable String email) {
        Student student = studentService.getStudentByEmail(email);
        return ResponseEntity.ok(student);
    }

    // get list of Books

    @GetMapping("/library/books")
    public ResponseEntity<List<Books>> getAllBooks() {
        log.info("list of books");
        List<Books> books = booksService.getAllBooks();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "These are the books");
        response.put("totalCount",  books.size());
        response.put("data", books);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Total-Count", String.valueOf(booksService.getAllBooks().size()))
                .header("X-message","these are the books")
                .body(booksService.getAllBooks());
    }

    // get book by id Number

    // GET book by ID
// URL → GET http://localhost:8080/api/v1/library/books/1
    @GetMapping("/books/{id}")
    public ResponseEntity<Map<String, Object>> getBookById(@PathVariable Long id) {
        log.info("REQUEST: Get book by id: {}", id);

        Books book = booksService.getBooksById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Book found successfully");
        response.put("data",    book);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Book-Id", String.valueOf(book.getBookId()))
                .header("X-Message", "Book found successfully")
                .body(response);
    }

    //get book by Ismn Number

    @GetMapping("/books/{isbn}")
    public ResponseEntity<Map<String, Object>> getBookByIsbn(@PathVariable Long isbn) {
        log.info("REQUEST: Get book by id: {}", isbn);

        Books book = booksService.getBooksById(isbn);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Book found successfully");
        response.put("data",    book);

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("X-Book-Id", String.valueOf(book.getBookId()))
                .header("X-Message", "Book found successfully")
                .body(response);
    }

    @PostMapping("/books")
    public ResponseEntity<Map<String, Object>> addBook(@RequestBody Books book) {
        log.info("REQUEST: Add book: {}", book.getTitle());

        Books saved = booksService.addBooks(book);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Book added successfully");
        response.put("data", saved);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("X-Book-Id", String.valueOf(saved.getBookId()))
                .header("X-Message", "Book added successfully")
                .body(response);
    }


}
