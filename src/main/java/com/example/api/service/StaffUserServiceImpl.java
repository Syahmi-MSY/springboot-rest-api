package com.example.api.service;

import com.example.api.entity.StaffUser;
import com.example.api.repository.StaffUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service: Marks this class as a Spring business service component.
@Service
// Implements UserService for the StaffUser type.
public class StaffUserServiceImpl implements UserService<StaffUser> {

    // Dependency Injection: Injecting the specific StaffUserRepository.
    private final StaffUserRepository staffUserRepository;

    // Constructor Injection: Spring provides the repository instance.
    public StaffUserServiceImpl(StaffUserRepository staffUserRepository) {
        this.staffUserRepository = staffUserRepository;
    }

    // --- IMPLEMENTATION OF UserService METHODS (CRUD) ---

    // Retrieves all StaffUser records.
    @Override
    public List<StaffUser> findAll() {
        return staffUserRepository.findAll();
    }

    // Retrieves a specific StaffUser by ID.
    @Override
    public Optional<StaffUser> findById(Long id) {
        return staffUserRepository.findById(id);
    }

    // Saves or updates a StaffUser record.
    @Override
    public StaffUser save(StaffUser user) {
        return staffUserRepository.save(user);
    }

    // Deletes a StaffUser record by ID.
    @Override
    public void deleteById(Long id) {
        staffUserRepository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        staffUserRepository.deleteAll();
    }
    
    // Implements the custom findByLastName method (simple implementation for now).
    @Override
    public List<StaffUser> findByLastName(String lastName) {
        // In a real application, we would call a custom repository method here.
        return staffUserRepository.findAll(); 
    }
}