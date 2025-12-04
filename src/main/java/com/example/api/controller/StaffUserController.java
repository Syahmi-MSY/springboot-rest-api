package com.example.api.controller;

import com.example.api.entity.StaffUser;
import com.example.api.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController and @RequestMapping define the API endpoints for staff users.
@RestController
@RequestMapping("/api/staffusers")
public class StaffUserController {

    // Dependency Injection: Inject the specific StaffUserService implementation.
    private final UserService<StaffUser> staffUserService;

    public StaffUserController(UserService<StaffUser> staffUserService) {
        this.staffUserService = staffUserService;
    }

    // --- 1. GET ALL STAFF USERS (GET /api/staffusers) ---
    @GetMapping
    public ResponseEntity<List<StaffUser>> getAllStaffUsers() {
        List<StaffUser> users = staffUserService.findAll();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // --- 2. GET STAFF USER BY ID (GET /api/staffusers/{id}) ---
    @GetMapping("/{id}")
    public ResponseEntity<StaffUser> getStaffUserById(@PathVariable Long id) {
        Optional<StaffUser> user = staffUserService.findById(id);

        // Returns 200 (OK) if found, 404 (NOT_FOUND) otherwise.
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                   .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- 3. CREATE NEW STAFF USER (POST /api/staffusers) ---
    @PostMapping
    public ResponseEntity<StaffUser> createStaffUser(@RequestBody StaffUser user) {
        StaffUser savedUser = staffUserService.save(user);
        // Returns the created user with 201 (CREATED) status code.
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // --- 4. UPDATE EXISTING STAFF USER (PUT /api/staffusers/{id}) ---
    @PutMapping("/{id}")
    public ResponseEntity<StaffUser> updateStaffUser(@PathVariable Long id, @RequestBody StaffUser userDetails) {
        Optional<StaffUser> user = staffUserService.findById(id);

        if (user.isPresent()) {
            StaffUser existingUser = user.get();
            // Update inherited fields:
            existingUser.setFirstName(userDetails.getFirstName());
            existingUser.setLastName(userDetails.getLastName());
            existingUser.setEmail(userDetails.getEmail());
            // Update StaffUser specific fields:
            existingUser.setStaffIdNumber(userDetails.getStaffIdNumber());
            existingUser.setOperationalArea(userDetails.getOperationalArea()); 

            StaffUser updatedUser = staffUserService.save(existingUser);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // --- 5. DELETE STAFF USER (DELETE /api/staffusers/{id}) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaffUser(@PathVariable Long id) {
        if (staffUserService.findById(id).isPresent()) {
            staffUserService.deleteById(id);
            // Returns 204 (NO_CONTENT) for successful deletion.
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}