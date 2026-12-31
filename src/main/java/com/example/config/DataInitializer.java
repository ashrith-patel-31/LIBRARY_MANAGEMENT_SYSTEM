
package com.example.library.config;

import com.example.library.entity.AppUser;
import com.example.library.entity.Book;
import com.example.library.entity.Role;
import com.example.library.repository.UserRepository;
import com.example.library.repository.BookRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seed(
            UserRepository users,
            BookRepository books,
            PasswordEncoder encoder) {

        return args -> {

            // Create Admin
            if (users.findByUsername("admin").isEmpty()) {
                AppUser admin = new AppUser();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                users.save(admin);
            }

            // Create Student
            if (users.findByUsername("student").isEmpty()) {
                AppUser student = new AppUser();
                student.setUsername("student");
                student.setPassword(encoder.encode("student123"));
                student.setRole(Role.STUDENT);
                users.save(student);
            }

            // Add sample book
            if (books.count() == 0) {
                Book book = new Book();
                book.setTitle("The Alchemist");
                book.setAuthor("Paulo Coelho");
                book.setIsbn("9780061122415");
                book.setQuantity(5);
                books.save(book);
            }
        };
    }
}
