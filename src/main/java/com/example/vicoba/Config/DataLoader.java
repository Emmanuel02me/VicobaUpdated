package com.example.vicoba.Config;

import com.example.vicoba.Entity.User;
import com.example.vicoba.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            String adminPhone = "admin"; // ← this is the phone you'll use to log in

            if (userRepo.findByPhone(adminPhone).isEmpty()) {
                // No admin exists → create one
                User admin = new User();
                admin.setName("Admin");
                admin.setPhone(adminPhone);
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");
                admin.setCreatedAt(LocalDateTime.now());
                userRepo.save(admin);
                System.out.println("✅ Admin created with phone: " + adminPhone);
            } else {
                // Admin exists → update password if it’s still plain text
                User existing = userRepo.findByPhone(adminPhone).get();
                if (!existing.getPassword().startsWith("$2a$")) {
                    existing.setPassword(encoder.encode("admin123"));
                    userRepo.save(existing);
                    System.out.println("🔐 Admin password encoded.");
                }
            }
        };
    }
}