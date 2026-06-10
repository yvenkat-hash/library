package com.library.library.entity;
import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id")
    private Long staffId;             // PK

    @Column(name = "staff_name", nullable = false)
    private String staffName;

    @Column(name = "email", unique = true)
    private String email;             // UNIQUE

    @Column(name = "role")
    private String role;              // ADMIN / LIBRARIAN

    @Column(name = "password", nullable = false)
    private String password;          // store  hashed

    @OneToMany
    private List<LibraryTransactions> transactions; // 1 staff → many transactions
}