package com.library.library.service;

import com.library.library.entity.Staff;
import com.library.library.exception.BadRequestException;
//import com.library.library.exception.StaffNotFoundException;
import com.library.library.exception.StaffNotFoundException;
import com.library.library.repository.StaffRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {

    private static final Logger log = LoggerFactory.getLogger(StaffService.class);

    @Autowired
    private StaffRepository staffRepository;

//    @Autowired
//    private PasswordEncoder passwordEncoder;

    // Get all staff
    public List<Staff> getAllStaff() {
        log.info("Fetching all staff");
        return staffRepository.findAll();
    }

    // Get staff by ID
    public Staff getStaffById(Long id) {
        log.info("Fetching staff with id: {}", id);
        return staffRepository.findById(id)
                .orElseThrow(() -> new StaffNotFoundException(id));
    }

    // Add staff
    public Staff addBook(Staff staff) {
        log.info("Adding new book: {}", staff.getStaffName());
        if (staff.getStaffName()==null|| staff.getStaffName().isBlank()) {
            throw new BadRequestException("name should not be empty");
        }
        if (staffRepository.existsByEmail(staff.getEmail())) {
            throw new BadRequestException("email already exists: " + staff.getEmail());
        }
        return staffRepository.save(staff);
    }


    // ✅ Update staff
//    public Staff updateStaff(Long id, Staff updatedStaff) {
//        log.info("Updating staff with id: {}", id);
//
//        // Find existing staff
//        Staff existing = staffRepository.findById(id)
//                .orElseThrow(() -> new StaffNotFoundException(id));
//
//        // Check email not taken by another staff
//        if (!existing.getEmail().equals(updatedStaff.getEmail()) &&
//                staffRepository.existsByEmail(updatedStaff.getEmail())) {
//            throw new BadRequestException("Email already exists: " + updatedStaff.getEmail());
//        }
//
//        // Update fields
//        existing.setStaffName(updatedStaff.getStaffName());
//        existing.setEmail(updatedStaff.getEmail());
//        existing.setRole(updatedStaff.getRole());
//
////        // Only update password if provided
////        if (updatedStaff.getPassword() != null &&
////                !updatedStaff.getPassword().isBlank()) {
////            existing.setPassword(passwordEncoder.encode(updatedStaff.getPassword()));
////            log.info("Password updated for staff: {}", existing.getStaffName());
////        }
////
////        Staff saved = staffRepository.save(existing);
////        log.info("Staff updated successfully: {}", saved.getStaffName());
////        return saved;
////    }

    // Delete staff
    public void deleteStaff(Long id) {
        log.warn("Deleting staff with id: {}", id);
        if (!staffRepository.existsById(id)) {
            throw new StaffNotFoundException(id);
        }
        staffRepository.deleteById(id);
    }
}