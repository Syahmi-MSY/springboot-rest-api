package com.example.api.controller;

import com.example.api.entity.CustomerUser;
import com.example.api.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController and @RequestMapping define the API endpoints for customer users.
@RestController
@RequestMapping("/api/customerusers")
public class CustomerUserController {

    // Dependency Injection: Inject the specific CustomerUserService implementation.
    private final UserService<CustomerUser> customerUserService;

    public CustomerUserController(UserService<CustomerUser> customerUserService) {
        this.customerUserService = customerUserService;
    }

    // --- 1. GET ALL CUSTOMER USERS (GET /api/customerusers) ---
    @GetMapping
    public ResponseEntity<List<CustomerUser>> getAllCustomerUsers() {
        List<CustomerUser> users = customerUserService.findAll();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // --- 2. GET CUSTOMER USER BY ID (GET /api/customerusers/{id}) ---
    @GetMapping("/{id}")
    public ResponseEntity<CustomerUser> getCustomerUserById(@PathVariable Long id) {
        Optional<CustomerUser> user = customerUserService.findById(id);

        // Returns 200 (OK) if found, 404 (NOT_FOUND) otherwise.
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                   .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- 3. CREATE NEW CUSTOMER USER (POST /api/customerusers) ---
    @PostMapping
    public ResponseEntity<CustomerUser> createCustomerUser(@RequestBody CustomerUser user) {
        CustomerUser savedUser = customerUserService.save(user);
        // Returns the created user with 201 (CREATED) status code.
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // --- 4. UPDATE EXISTING CUSTOMER USER (PUT /api/customerusers/{id}) ---
    @PutMapping("/{id}")
    public ResponseEntity<CustomerUser> updateCustomerUser(@PathVariable Long id, @RequestBody CustomerUser userDetails) {
        Optional<CustomerUser> user = customerUserService.findById(id);

        if (user.isPresent()) {
            CustomerUser existingUser = user.get();
            // Update inherited fields:
            existingUser.setFirstName(userDetails.getFirstName());
            existingUser.setLastName(userDetails.getLastName());
            existingUser.setEmail(userDetails.getEmail());
            // Update CustomerUser specific fields:
            existingUser.setOrderCount(userDetails.getOrderCount()); 
            existingUser.setNewsletterSubscription(userDetails.isNewsletterSubscription()); 

            CustomerUser updatedUser = customerUserService.save(existingUser);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // --- 5. DELETE CUSTOMER USER (DELETE /api/customerusers/{id}) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerUser(@PathVariable Long id) {
        if (customerUserService.findById(id).isPresent()) {
            customerUserService.deleteById(id);
            // Returns 204 (NO_CONTENT) for successful deletion.
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}