package com.p11.books_api_demo.mapper;

import com.p11.books_api_demo.dto.BookDto;
import com.p11.books_api_demo.entity.Book;

public class BookMapper {
    public static BookDto toDto(Book b) {
        BookDto dto = new BookDto();
        dto.id = b.getId();
        dto.title = b.getTitle();
        dto.author = b.getAuthor();
        dto.email = b.getEmail();
        dto.phoneNumber = b.getPhoneNumber();
        return dto;
    }

    public static Book toEntity(BookDto dto) {
        Book b = new Book();
        b.setId(dto.id);
        b.setTitle(dto.title);
        b.setAuthor(dto.author);
        b.setEmail(dto.email);
        b.setPhoneNumber(dto.phoneNumber);
        return b;
    }

    public static void updateEntity(Book b, BookDto dto) {
        b.setTitle(dto.title);
        b.setAuthor(dto.author);
        b.setEmail(dto.email);
        b.setPhoneNumber(dto.phoneNumber);
    }
}
