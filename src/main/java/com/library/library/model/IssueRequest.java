package com.library.library.model;

public class IssueRequest {

    private Long studentId;
    private Long bookId;
    private Long staffId;

    // Getters & Setters
    public Long getStudentId()               { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getBookId()            { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public Long getStaffId()               { return staffId; }
    public void setStaffId(Long staffId)   { this.staffId = staffId; }
}