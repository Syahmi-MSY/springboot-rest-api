package com.example.api.entity;

import jakarta.persistence.Entity;

// @Entity: Marks this class as a JPA entity. Hibernate will create a table named 'customer_user' 
// in the database.
@Entity
public class CustomerUser extends User {

    // Unique field for CustomerUser: indicates if they are signed up for the newsletter.
    private boolean newsletterSubscription;

    // Unique field for CustomerUser: their total order count (example statistic).
    private int orderCount; 

    // --- CONSTRUCTORS ---
    
    // Default no-argument constructor (required by JPA/Hibernate).
    public CustomerUser() {
    }

    // Full constructor for creating a CustomerUser. Calls the parent (User) constructor.
    public CustomerUser(String firstName, String lastName, String email, boolean newsletterSubscription, int orderCount) {
        super(firstName, lastName, email, "Customer"); // Sets the userType to "Customer" in the parent class
        this.newsletterSubscription = newsletterSubscription;
        this.orderCount = orderCount;
    }

    // --- GETTERS and SETTERS ---

    public boolean isNewsletterSubscription() {
        return newsletterSubscription;
    }

    public void setNewsletterSubscription(boolean newsletterSubscription) {
        this.newsletterSubscription = newsletterSubscription;
    }

    public int getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(int orderCount) {
        this.orderCount = orderCount;
    }

    // --- POLYMORPHISM: Implementation of the abstract method from the parent User class ---
    
    // Provides a unique role description for the CustomerUser type.
    @Override
    public String getRoleDescription() {
        String subStatus = this.newsletterSubscription ? "Subscribed to Newsletter" : "Not Subscribed";
        return "External Customer (" + subStatus + ") with " + this.orderCount + " total orders.";
    }
}