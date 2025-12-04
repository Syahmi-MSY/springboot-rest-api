package com.example.api.repository;

import com.example.api.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository: Marks this interface as a data access component for Spring.
@Repository
// This interface extends JpaRepository<EntityClass, IdType>.
// It provides all standard CRUD methods for the AdminUser entity.
public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

    // Custom query method: Spring Data JPA automatically implements the query 
    // to find an AdminUser based on their email.
    AdminUser findByEmail(String email);
}