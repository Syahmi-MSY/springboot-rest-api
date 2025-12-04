package com.example.api.entity;

import jakarta.persistence.Entity;

// @Entity: Marks this class as a JPA entity, meaning it corresponds to a table in the database.
// Hibernate will create a table named 'admin_user' (by default, based on the class name).
@Entity
public class AdminUser extends User {

    // Unique field for AdminUser (example of inheritance-specific attribute)
    private String adminDepartment;

    // --- CONSTRUCTORS ---
    
    // Default no-argument constructor (required by JPA/Hibernate).
    public AdminUser() {
    }

    // Full constructor for creating an AdminUser. It calls the parent (User) constructor 
    // using 'super()' to initialize inherited fields.
    public AdminUser(String firstName, String lastName, String email, String adminDepartment) {
        super(firstName, lastName, email, "Admin"); // Sets the userType to "Admin" in the parent class
        this.adminDepartment = adminDepartment;
    }

    // --- GETTERS and SETTERS ---

    public String getAdminDepartment() {
        return adminDepartment;
    }

    public void setAdminDepartment(String adminDepartment) {
        this.adminDepartment = adminDepartment;
    }

    // --- POLYMORPHISM: Implementation of the abstract method from the parent User class ---
    
    // @Override: Ensures we are correctly implementing the method defined in the parent class.
    @Override
    public String getRoleDescription() {
        // This method provides a unique behavior for the AdminUser type.
        return "System Administrator with full access to all resources in the " + this.adminDepartment + " department.";
    }
}