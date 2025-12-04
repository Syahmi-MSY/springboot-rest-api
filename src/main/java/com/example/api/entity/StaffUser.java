package com.example.api.entity;

import jakarta.persistence.Entity;

// @Entity: Marks this class as a JPA entity, meaning it corresponds to a table named 'staff_user' 
// in the database.
@Entity
public class StaffUser extends User {

    // Unique field for StaffUser: an internal staff ID.
    private String staffIdNumber;
    
    // Unique field for StaffUser: their primary operational area.
    private String operationalArea;

    // --- CONSTRUCTORS ---
    
    // Default no-argument constructor (required by JPA/Hibernate).
    public StaffUser() {
    }

    // Full constructor for creating a StaffUser. Calls the parent (User) constructor 
    // to initialize inherited fields.
    public StaffUser(String firstName, String lastName, String email, String staffIdNumber, String operationalArea) {
        super(firstName, lastName, email, "Staff"); // Sets the userType to "Staff" in the parent class
        this.staffIdNumber = staffIdNumber;
        this.operationalArea = operationalArea;
    }

    // --- GETTERS and SETTERS ---

    public String getStaffIdNumber() {
        return staffIdNumber;
    }

    public void setStaffIdNumber(String staffIdNumber) {
        this.staffIdNumber = staffIdNumber;
    }

    public String getOperationalArea() {
        return operationalArea;
    }

    public void setOperationalArea(String operationalArea) {
        this.operationalArea = operationalArea;
    }

    // --- POLYMORPHISM: Implementation of the abstract method from the parent User class ---
    
    // Provides a unique role description for the StaffUser type.
    @Override
    public String getRoleDescription() {
        return "Internal Staff member (ID: " + this.staffIdNumber + ") focused on the " + this.operationalArea + " area operations.";
    }
}