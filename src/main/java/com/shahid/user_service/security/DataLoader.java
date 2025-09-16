package com.shahid.user_service.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.shahid.user_service.Entity.AppUser;
import com.shahid.user_service.dao.AppUserRepository;


@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner run(AppUserRepository repository, PasswordEncoder encoder) {
    	System.out.println("Inserting test users...");

        return args -> {
        	System.out.println("Inserting test users...");

            AppUser user1 = new AppUser();
            user1.setUsername("admin");
            user1.setPassword(encoder.encode("admin123"));
            user1.setRole("ADMIN");

            AppUser user2 = new AppUser();
            user2.setUsername("user");
            user2.setPassword(encoder.encode("user123"));
            user2.setRole("USER");

            repository.save(user1);
            repository.save(user2);
        };
    }
}
