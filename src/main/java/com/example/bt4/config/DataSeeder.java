package com.example.bt4.config;

import com.example.bt4.entity.User;
import com.example.bt4.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    CommandLineRunner bt4Runner(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                User user = new User();
                user.setUsername("demo");
                user.setPassword("$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy");
                user.setRole("USER");
                user.setEnabled(true);
                userRepository.save(user);
            }
            log.info("BT4 đã khởi động. UserDetailServiceCustom sẵn sàng truy vấn tài khoản từ database.");
        };
    }
}
