package com.example.api.service;

import com.example.api.entity.CustomerUser;
import com.example.api.repository.CustomerUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service: Marks this class as a Spring business service component.
@Service
// Implements UserService for the CustomerUser type.
public class CustomerUserServiceImpl implements UserService<CustomerUser> {

    // Dependency Injection: Injecting the specific CustomerUserRepository.
    private final CustomerUserRepository customerUserRepository;

    // Constructor Injection: Spring provides the repository instance.
    public CustomerUserServiceImpl(CustomerUserRepository customerUserRepository) {
        this.customerUserRepository = customerUserRepository;
    }

    // --- IMPLEMENTATION OF UserService METHODS (CRUD) ---

    // Retrieves all CustomerUser records.
    @Override
    public List<CustomerUser> findAll() {
        return customerUserRepository.findAll();
    }

    // Retrieves a specific CustomerUser by ID.
    @Override
    public Optional<CustomerUser> findById(Long id) {
        return customerUserRepository.findById(id);
    }

    // Saves or updates a CustomerUser record.
    @Override
    public CustomerUser save(CustomerUser user) {
        // Example Business Logic: Check if order count is negative before saving
        if (user.getOrderCount() < 0) {
            // In a real application, we would throw a custom exception here.
            System.err.println("Warning: Attempted to save CustomerUser with negative order count.");
            return null; // Return null or throw exception to indicate failure
        }
        return customerUserRepository.save(user);
    }

    // Deletes a CustomerUser record by ID.
    @Override
    public void deleteById(Long id) {
        customerUserRepository.deleteById(id);
    }

    @Override
    public void deleteAll() {
        customerUserRepository.deleteAll();
    }
    
    // Implements the custom findByLastName method (simple implementation for now).
    @Override
    public List<CustomerUser> findByLastName(String lastName) {
        // In a real application, we would call a custom repository method here.
        return customerUserRepository.findAll(); 
    }
}