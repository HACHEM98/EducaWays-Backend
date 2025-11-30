package com.educaways.repository;

import com.educaways.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    Page<Book> findByIsActiveTrue(Pageable pageable);
    
    @Query("SELECT b FROM Book b WHERE b.isActive = true AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Book> searchBooks(@Param("query") String query, Pageable pageable);
    
    @Query("SELECT DISTINCT b FROM Book b JOIN b.genres g WHERE b.isActive = true AND g IN :genres")
    Page<Book> findByGenresIn(@Param("genres") List<String> genres, Pageable pageable);
    
    @Query("SELECT DISTINCT b FROM Book b WHERE b.isActive = true AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :query, '%'))) AND " +
           "EXISTS (SELECT 1 FROM b.genres g WHERE g IN :genres)")
    Page<Book> searchBooksByGenres(@Param("query") String query, 
                                    @Param("genres") List<String> genres, 
                                    Pageable pageable);
}

