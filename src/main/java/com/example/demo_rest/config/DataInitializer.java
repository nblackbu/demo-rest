package com.example.demo_rest.config;

import com.example.demo_rest.model.User;
import com.example.demo_rest.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User("Анна", "anna@mail.com"));
                userRepository.save(new User("Иван", "ivan@mail.com"));
                userRepository.save(new User("Мария", "maria@mail.com"));
            }
        };
    }
}
