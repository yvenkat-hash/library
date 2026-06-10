package com.library.library.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


import java.util.List;


import java.time.LocalDate;

@Entity
@Table(name = "Students")
@Data
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;           // PK

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "email", unique = true)
    private String email;             // UNIQUE

    @Column(name = "reg_date")
    private LocalDate regDate;

    @Column(name = "course")
    private String course;

    @Column(name = "phone")
    private String phone;

    @Column(name = "status")
    private String status;


    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getRegDate() {
        return regDate;
    }

    public void setRegDate(LocalDate regDate) {
        this.regDate = regDate;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
         // ACTIVE / INACTIVE

   @OneToMany
   private List<LibraryTransactions> transactions; // 1 student → many transactions
}
