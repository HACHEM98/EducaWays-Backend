package com.educaways.service;

import com.educaways.dto.request.CreateBookRequest;
import com.educaways.dto.request.UpdateBookRequest;
import com.educaways.dto.response.BookResponse;
import com.educaways.dto.response.PageResponse;
import com.educaways.exception.ResourceNotFoundException;
import com.educaways.mapper.BookMapper;
import com.educaways.model.Book;
import com.educaways.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    
    @Cacheable(value = "books", key = "#id")
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .filter(Book::getIsActive)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return bookMapper.toResponse(book);
    }
    
    public PageResponse<BookResponse> getAllBooks(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") 
                ? Sort.by(sortBy).descending() 
                : Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Book> bookPage = bookRepository.findByIsActiveTrue(pageable);
        
        List<BookResponse> content = bookPage.getContent().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<BookResponse>builder()
                .content(content)
                .page(bookPage.getNumber())
                .size(bookPage.getSize())
                .totalElements(bookPage.getTotalElements())
                .totalPages(bookPage.getTotalPages())
                .first(bookPage.isFirst())
                .last(bookPage.isLast())
                .build();
    }
    
    public PageResponse<BookResponse> searchBooks(String query, List<String> genres, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Book> bookPage;
        
        if (query != null && !query.trim().isEmpty() && genres != null && !genres.isEmpty()) {
            bookPage = bookRepository.searchBooksByGenres(query, genres, pageable);
        } else if (query != null && !query.trim().isEmpty()) {
            bookPage = bookRepository.searchBooks(query, pageable);
        } else if (genres != null && !genres.isEmpty()) {
            bookPage = bookRepository.findByGenresIn(genres, pageable);
        } else {
            bookPage = bookRepository.findByIsActiveTrue(pageable);
        }
        
        List<BookResponse> content = bookPage.getContent().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<BookResponse>builder()
                .content(content)
                .page(bookPage.getNumber())
                .size(bookPage.getSize())
                .totalElements(bookPage.getTotalElements())
                .totalPages(bookPage.getTotalPages())
                .first(bookPage.isFirst())
                .last(bookPage.isLast())
                .build();
    }
    
    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookResponse createBook(CreateBookRequest request) {
        Book book = bookMapper.toEntity(request);
        book = bookRepository.save(book);
        return bookMapper.toResponse(book);
    }
    
    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookResponse updateBook(Long id, UpdateBookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        
        bookMapper.updateEntityFromRequest(request, book);
        book = bookRepository.save(book);
        
        return bookMapper.toResponse(book);
    }
    
    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        book.setIsActive(false);
        bookRepository.save(book);
    }
}

