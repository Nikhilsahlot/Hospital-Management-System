package com.nikhil.project.hospitalManagement;

import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.entity.type.RoleType;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Set;

@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration.class
})
public class HospitalManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
    }

    // his will run once when the app starts
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                String encodedPassword = new BCryptPasswordEncoder().encode("admin123");
                User admin = User.builder()
                        .username("admin")
                        .password(encodedPassword)
                        .roles(Set.of(RoleType.ADMIN)) // Give admin role
                        .build();
                userRepository.save(admin);
                System.out.println("Admin user created: username=admin, password=admin123");
            } else {
                System.out.println("Admin user already exists, skipping creation.");
            }
        };
    }
}
