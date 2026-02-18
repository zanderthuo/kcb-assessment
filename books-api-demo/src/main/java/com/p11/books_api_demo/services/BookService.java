package com.p11.books_api_demo.services;

import com.p11.books_api_demo.dto.BookDto;
import com.p11.books_api_demo.entity.Book;
import com.p11.books_api_demo.mapper.BookMapper;
import com.p11.books_api_demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repo;

    public BookDto create(BookDto dto) {
        Book saved = repo.save(BookMapper.toEntity(dto));
        return BookMapper.toDto(saved);
    }

    public List<BookDto> findAll() {
        return repo.findAll().stream().map(BookMapper::toDto).toList();
    }

    public BookDto findById(Long id) {
        Book b = repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
        return BookMapper.toDto(b);
    }

    public BookDto update(Long id, BookDto dto) {
        Book b = repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
        BookMapper.updateEntity(b, dto);
        return BookMapper.toDto(repo.save(b));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}