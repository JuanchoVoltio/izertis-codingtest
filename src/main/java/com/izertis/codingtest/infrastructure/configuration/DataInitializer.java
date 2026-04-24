package com.izertis.codingtest.infrastructure.configuration;

import com.izertis.codingtest.infrastructure.persistence.jpa.entity.User;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

//    @Bean
//    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//        return args -> {
//            // Check if users already exist
//            if (userRepository.findByUsername("admin").isEmpty()) {
//                User admin = new User();
//                admin.setUsername("admin");
//                admin.setPassword(passwordEncoder.encode("blabla123"));
//                userRepository.save(admin);
//                System.out.println("✓ Admin user created");
//            }
//
//            if (userRepository.findByUsername("user").isEmpty()) {
//                User user = new User();
//                user.setUsername("user");
//                user.setPassword(passwordEncoder.encode("blabla123"));
//                userRepository.save(user);
//                System.out.println("✓ User user created");
//            }
//        };
//    }
}
