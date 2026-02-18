package com.p11.books_api_demo.repository;

import com.p11.books_api_demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}
