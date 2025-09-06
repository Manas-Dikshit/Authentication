package com.example.Login_System.intializer;

import com.example.Login_System.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private com.example.Login_System.repository.UnifiedRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create a super admin if not exists
        String email = "superadmin@example.com";

        if (userRepo.findByEmail(email).isEmpty()) {
            User superAdmin = new User();
            superAdmin.setName("Super Admin");
            superAdmin.setEmail(email);
            superAdmin.setPhoneNumber("9999999999");
            superAdmin.setDepartment("Administration");
            superAdmin.setCollegeId("SA-001");
            superAdmin.setRole("ROLE_SUPER_ADMIN");
            superAdmin.setPassword(passwordEncoder.encode("SuperSecret123")); // default password
            superAdmin.setEnabled(true);

            userRepo.save(superAdmin);
            System.out.println("✅ Super Admin created: " + email + " / SuperSecret123");
        } else {
            System.out.println("ℹ️ Super Admin already exists");
        }
    }
}