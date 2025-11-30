package com.educaways.config;

import com.educaways.model.*;
import com.educaways.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final AchievementRepository achievementRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create Admin User
        Set<String> adminInterests = new HashSet<>();
        adminInterests.add("Technology");
        adminInterests.add("Education");
        
        User admin = User.builder()
                .email("admin@educaways.com")
                .password(passwordEncoder.encode("admin123"))
                .name("Admin User")
                .avatarUrl("https://via.placeholder.com/150")
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .interests(adminInterests)
                .role(Role.ROLE_ADMIN)
                .build();
        userRepository.save(admin);
        
        // Create Regular Users
        Set<String> user1Interests = new HashSet<>();
        user1Interests.add("Fiction");
        user1Interests.add("Adventure");
        
        User user1 = User.builder()
                .email("john.doe@example.com")
                .password(passwordEncoder.encode("password123"))
                .name("John Doe")
                .avatarUrl("https://via.placeholder.com/150")
                .dateOfBirth(LocalDate.of(1995, 5, 15))
                .interests(user1Interests)
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user1);
        
        Set<String> user2Interests = new HashSet<>();
        user2Interests.add("Science");
        user2Interests.add("History");
        
        User user2 = User.builder()
                .email("jane.smith@example.com")
                .password(passwordEncoder.encode("password123"))
                .name("Jane Smith")
                .avatarUrl("https://via.placeholder.com/150")
                .dateOfBirth(LocalDate.of(1998, 8, 20))
                .interests(user2Interests)
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user2);
        
        // Create Books
        Set<String> fictionGenres = new HashSet<>();
        fictionGenres.add("Fiction");
        fictionGenres.add("Adventure");
        
        Book book1 = Book.builder()
                .title("The Great Adventure")
                .author("John Author")
                .description("An exciting adventure story about a young explorer discovering new worlds.")
                .coverImageUrl("https://via.placeholder.com/300x400")
                .totalPages(350)
                .genres(fictionGenres)
                .isActive(true)
                .build();
        bookRepository.save(book1);
        
        Set<String> sciFiGenres = new HashSet<>();
        sciFiGenres.add("Science Fiction");
        sciFiGenres.add("Fantasy");
        
        Book book2 = Book.builder()
                .title("Future Worlds")
                .author("Jane Writer")
                .description("A science fiction novel exploring the possibilities of future technology.")
                .coverImageUrl("https://via.placeholder.com/300x400")
                .totalPages(450)
                .genres(sciFiGenres)
                .isActive(true)
                .build();
        bookRepository.save(book2);
        
        Set<String> mysteryGenres = new HashSet<>();
        mysteryGenres.add("Mystery");
        mysteryGenres.add("Thriller");
        
        Book book3 = Book.builder()
                .title("The Mystery of the Lost City")
                .author("Detective Author")
                .description("A thrilling mystery novel about an ancient lost city.")
                .coverImageUrl("https://via.placeholder.com/300x400")
                .totalPages(280)
                .genres(mysteryGenres)
                .isActive(true)
                .build();
        bookRepository.save(book3);
        
        Set<String> historyGenres = new HashSet<>();
        historyGenres.add("History");
        historyGenres.add("Non-Fiction");
        
        Book book4 = Book.builder()
                .title("World History: A Comprehensive Guide")
                .author("Historian Writer")
                .description("A comprehensive guide to world history from ancient times to modern day.")
                .coverImageUrl("https://via.placeholder.com/300x400")
                .totalPages(600)
                .genres(historyGenres)
                .isActive(true)
                .build();
        bookRepository.save(book4);
        
        Set<String> romanceGenres = new HashSet<>();
        romanceGenres.add("Romance");
        romanceGenres.add("Drama");
        
        Book book5 = Book.builder()
                .title("Love in the City")
                .author("Romance Author")
                .description("A heartwarming romance story set in a bustling city.")
                .coverImageUrl("https://via.placeholder.com/300x400")
                .totalPages(320)
                .genres(romanceGenres)
                .isActive(true)
                .build();
        bookRepository.save(book5);
        
        // Create Achievements
        Achievement achievement1 = Achievement.builder()
                .code("FIRST_100_PAGES")
                .name("First 100 Pages")
                .description("Read your first 100 pages")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.TOTAL_PAGES)
                .requiredValue(100)
                .build();
        achievementRepository.save(achievement1);
        
        Achievement achievement2 = Achievement.builder()
                .code("BOOK_WORM")
                .name("Book Worm")
                .description("Read 1000 pages")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.TOTAL_PAGES)
                .requiredValue(1000)
                .build();
        achievementRepository.save(achievement2);
        
        Achievement achievement3 = Achievement.builder()
                .code("WEEK_STREAK")
                .name("Week Warrior")
                .description("Maintain a 7-day reading streak")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.STREAK_DAYS)
                .requiredValue(7)
                .build();
        achievementRepository.save(achievement3);
        
        Achievement achievement4 = Achievement.builder()
                .code("MONTH_STREAK")
                .name("Monthly Reader")
                .description("Maintain a 30-day reading streak")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.STREAK_DAYS)
                .requiredValue(30)
                .build();
        achievementRepository.save(achievement4);
        
        Achievement achievement5 = Achievement.builder()
                .code("FIRST_BOOK")
                .name("First Book Completed")
                .description("Complete your first book")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.BOOKS_COMPLETED)
                .requiredValue(1)
                .build();
        achievementRepository.save(achievement5);
        
        Achievement achievement6 = Achievement.builder()
                .code("HOUR_READER")
                .name("Hour Reader")
                .description("Read for 60 minutes")
                .iconUrl("https://via.placeholder.com/64")
                .type(Achievement.AchievementType.TOTAL_MINUTES)
                .requiredValue(60)
                .build();
        achievementRepository.save(achievement6);
        
        System.out.println("Data initialization completed!");
        System.out.println("Admin credentials: admin@educaways.com / admin123");
        System.out.println("User credentials: john.doe@example.com / password123");
    }
}

