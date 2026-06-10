package com.library.library.repository;


import com.library.library.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository <Staff, Long> {

    Optional<Staff> findByEmail(String email);
    boolean existsByEmail(String email);
}
