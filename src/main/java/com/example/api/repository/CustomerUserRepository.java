package com.example.api.repository;

import com.example.api.entity.CustomerUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; // Needed to return a list of users

@Repository
// Extends JpaRepository for CustomerUser CRUD.
public interface CustomerUserRepository extends JpaRepository<CustomerUser, Long> {

    // Custom method to find a list of CustomerUsers based on the status of their newsletter subscription.
    List<CustomerUser> findByNewsletterSubscription(boolean subscriptionStatus);
}