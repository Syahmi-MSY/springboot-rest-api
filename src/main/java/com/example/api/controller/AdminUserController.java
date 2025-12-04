package com.example.api.controller;

import com.example.api.entity.AdminUser;
import com.example.api.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// @RestController: A convenience annotation that combines @Controller and @ResponseBody. 
// It tells Spring that this class handles web requests and the methods return data 
// (not view names), automatically serialized into JSON/XML.
@RestController
// @RequestMapping: Maps all methods in this controller to a specific base URL path.
@RequestMapping("/api/adminusers")
public class AdminUserController {

    // Dependency Injection: We need the AdminUserService implementation.
    // We use the generic UserService interface for loose coupling.
    private final UserService<AdminUser> adminUserService;

    // Constructor Injection: Spring provides the service instance.
    public AdminUserController(UserService<AdminUser> adminUserService) {
        this.adminUserService = adminUserService;
    }

    // --- 1. GET ALL ADMIN USERS ---
    // Maps HTTP GET requests to the base path /api/adminusers
    @GetMapping
    public ResponseEntity<List<AdminUser>> getAllAdminUsers() {
        // Calls the service layer to retrieve all AdminUser entities.
        List<AdminUser> users = adminUserService.findAll();
        // Returns the list with an HTTP status code of 200 (OK).
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // --- 2. GET ADMIN USER BY ID ---
    // Maps HTTP GET requests to /api/adminusers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminUserById(@PathVariable Long id) {
        // @PathVariable extracts the 'id' from the URL path.
        Optional<AdminUser> user = adminUserService.findById(id);

        // Uses a lambda expression to handle the Optional result:
        // If present, return the user with 200 (OK).
        // If not present, return 404 (NOT_FOUND).
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                   .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- 3. CREATE NEW ADMIN USER ---
    // Maps HTTP POST requests to the base path /api/adminusers
    @PostMapping
    public ResponseEntity<AdminUser> createAdminUser(@RequestBody AdminUser user) {
        // @RequestBody converts the incoming JSON payload into an AdminUser object.
        AdminUser savedUser = adminUserService.save(user);
        // Returns the newly created user with 201 (CREATED) status code.
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // --- 4. UPDATE EXISTING ADMIN USER ---
    // Maps HTTP PUT requests to /api/adminusers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> updateAdminUser(@PathVariable Long id, @RequestBody AdminUser userDetails) {
        Optional<AdminUser> user = adminUserService.findById(id);

        if (user.isPresent()) {
            AdminUser existingUser = user.get();
            // Update fields using data from the request body (userDetails).
            existingUser.setFirstName(userDetails.getFirstName());
            existingUser.setLastName(userDetails.getLastName());
            existingUser.setEmail(userDetails.getEmail());
            existingUser.setAdminDepartment(userDetails.getAdminDepartment()); // Specific AdminUser field

            // Save the updated entity back to the database.
            AdminUser updatedUser = adminUserService.save(existingUser);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } else {
            // User not found, return 404.
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // --- 5. DELETE ADMIN USER ---
    // Maps HTTP DELETE requests to /api/adminusers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdminUser(@PathVariable Long id) {
        if (adminUserService.findById(id).isPresent()) {
            adminUserService.deleteById(id);
            // Returns 204 (NO_CONTENT) indicating successful deletion.
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // User not found, nothing to delete, return 404.
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}