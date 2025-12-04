package com.example.api.service;

import com.example.api.entity.User;
import java.util.List;
import java.util.Optional;

// This interface defines the contract for all user-related business operations.
// It uses generics (<T extends User>) to allow the implementation class 
// to specify exactly which type of user (AdminUser, StaffUser, CustomerUser) it handles.
public interface UserService<T extends User> {
    
    // Retrieves a list of all users of the specific type (T).
    List<T> findAll();

    // Retrieves a single user of type (T) by their ID.
    Optional<T> findById(Long id);

    // Saves a new user or updates an existing one (of type T) to the database.
    T save(T user);

    // Deletes a user of type T by their ID.
    void deleteById(Long id);

    void deleteAll();
    
    // Finds all users by last name (this method ensures all implementations match the contract).
    List<T> findByLastName(String lastName);
}