package com.example.api.repository;

import com.example.api.entity.StaffUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Extends JpaRepository for StaffUser CRUD.
public interface StaffUserRepository extends JpaRepository<StaffUser, Long> {

    // Custom method to find a StaffUser by their unique staff ID number.
    StaffUser findByStaffIdNumber(String staffIdNumber);
}