package com.library.library.repository;

import com.library.library.entity.LibraryTransactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<LibraryTransactions, Long>{


    // Find all transactions by student
    List<LibraryTransactions> findByStudentStudentId(Long studentId);

    // Find all transactions by book
    @Query("SELECT t FROM LibraryTransactions t WHERE t.books.bookId = :bookId")
    List<LibraryTransactions> findByBookId(@Param("bookId") Long bookId);

    // Find active transactions (not returned)
    @Query("SELECT t FROM LibraryTransactions t WHERE t.student.status = :status")
    List<LibraryTransactions> findByStatus(@Param("status") String status);

    // Find active transaction for specific book
//    @Query("SELECT t FROM LibraryTransactions t WHERE t.books.bookId = :bookId AND t.status = :status")
//    List<LibraryTransactions> findByBookIdAndStatus(
//            @Param("bookId") Long bookId,
//      @Param("status") String status);
}



