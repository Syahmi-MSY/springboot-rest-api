package com.example.api;

import com.example.api.entity.AdminUser;
import com.example.api.entity.CustomerUser;
import com.example.api.entity.StaffUser;
import com.example.api.service.UserService;
import com.example.api.repository.AdminUserRepository; 
import com.example.api.repository.StaffUserRepository;   
import com.example.api.repository.CustomerUserRepository; 

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional; 

@Component
@Transactional 
public class DataSeeder implements CommandLineRunner {

    // Fields to store the actual IDs of the first user created for the test
    private Long adminIdToTest = 0L;
    private Long staffIdToTest = 0L;
    private Long customerIdToTest = 0L;

    // Services are used for business logic (saving/deleting)
    private final UserService<AdminUser> adminUserService;
    private final UserService<StaffUser> staffUserService;
    private final UserService<CustomerUser> customerUserService;

    // Repositories are used here *only* for direct test retrieval (findById)
    private final AdminUserRepository adminUserRepository;
    private final StaffUserRepository staffUserRepository;
    private final CustomerUserRepository customerUserRepository;

    // --- CONSTRUCTOR ---
    public DataSeeder(
            UserService<AdminUser> adminUserService,
            UserService<StaffUser> staffUserService,
            UserService<CustomerUser> customerUserService,
            AdminUserRepository adminUserRepository, 
            StaffUserRepository staffUserRepository, 
            CustomerUserRepository customerUserRepository) {

        this.adminUserService = adminUserService;
        this.staffUserService = staffUserService;
        this.customerUserService = customerUserService;
        this.adminUserRepository = adminUserRepository;
        this.staffUserRepository = staffUserRepository;
        this.customerUserRepository = customerUserRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Starting Data Seeding & Cleanup ---");

        // ----------------------------------------------------
        // 1. CLEANUP (Deletes all existing data in the tables)
        // ----------------------------------------------------
        System.out.println("Cleaning Admin, Staff, and Customer tables...");
        adminUserService.deleteAll();
        staffUserService.deleteAll();
        customerUserService.deleteAll();
        System.out.println("Cleanup complete. Starting 30 insertions.");

        // ----------------------------------------------------
        // 2. SEEDING (Insert 10 users of each type)
        // ----------------------------------------------------
        for (int i = 1; i <= 10; i++) {
            AdminUser admin = new AdminUser("Admin_" + i, "A_Lastname", "admin" + i + "@corp.com", "IT Dept " + i);
            StaffUser staff = new StaffUser("Staff_" + i, "S_Lastname", "staff" + i + "@corp.com", "S" + (1000 + i), "Area " + i);
            CustomerUser customer = new CustomerUser("Cust_" + i, "C_Lastname", "customer" + i + "@client.com", (i % 2 == 0), i * 2);

            AdminUser savedAdmin = adminUserService.save(admin);
            StaffUser savedStaff = staffUserService.save(staff);
            CustomerUser savedCustomer = customerUserService.save(customer);

            // Capture the actual ID of the first inserted user (i=1)
            if (i == 1) {
                adminIdToTest = savedAdmin.getId();
                staffIdToTest = savedStaff.getId();
                customerIdToTest = savedCustomer.getId();
            }
        }

        // ----------------------------------------------------
        // 3. POLYMORPHISM TEST (Retrieve and print role descriptions)
        // ----------------------------------------------------
        System.out.println("--- Testing Polymorphism with IDs: Admin=" + adminIdToTest + 
                           ", Staff=" + staffIdToTest + ", Customer=" + customerIdToTest + " ---");

        // Retrieve the first user using the actual captured ID
        AdminUser admin1 = adminUserRepository.findById(adminIdToTest).orElse(null);
        StaffUser staff1 = staffUserRepository.findById(staffIdToTest).orElse(null);
        CustomerUser customer1 = customerUserRepository.findById(customerIdToTest).orElse(null);

        if (admin1 != null) {
            System.out.println("Admin 1 Role: " + admin1.getRoleDescription()); 
        } else {
            System.err.println("Failed to retrieve AdminUser " + adminIdToTest + " for polymorphism test.");
        }

        if (staff1 != null) {
            System.out.println("Staff 1 Role: " + staff1.getRoleDescription()); 
        } else {
            System.err.println("Failed to retrieve StaffUser " + staffIdToTest + " for polymorphism test.");
        }

        if (customer1 != null) {
            System.out.println("Customer 1 Role: " + customer1.getRoleDescription()); 
        } else {
            System.err.println("Failed to retrieve CustomerUser " + customerIdToTest + " for polymorphism test.");
        }

        System.out.println("--- Successfully Seeded 30 Records (10 for each table) ---");
    }
}