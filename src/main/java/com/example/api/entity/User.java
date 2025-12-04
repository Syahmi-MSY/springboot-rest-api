package com.example.api.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass; // THIS IS THE CRITICAL LINE

// @MappedSuperclass: This Spring Data JPA annotation tells Hibernate 
// that this class is a parent whose fields should be included 
// in the tables of its subclasses. It will NOT create a 'User' table itself.
@MappedSuperclass 
public abstract class User {

    // @Id: Designates the field as the primary key of the table.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id; // Protected access to allow subclasses to access it directly

    protected String firstName;
    protected String lastName;
    protected String email;
    protected String userType; 

    // --- CONSTRUCTORS ---

    // Default no-argument constructor (required by JPA/Hibernate).
    public User() {
    }

    // Constructor for creating new users.
    public User(String firstName, String lastName, String email, String userType) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.userType = userType;
    }

    // --- GETTERS and SETTERS --- (Skipped here for brevity, ensure they are present)
    // ... (Your getters and setters for all fields) ...

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    // --- POLYMORPHIC METHOD ---
    public abstract String getRoleDescription();
}